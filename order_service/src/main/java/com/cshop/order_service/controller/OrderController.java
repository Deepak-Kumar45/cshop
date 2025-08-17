package com.cshop.order_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cshop.order_service.clients.InventoryClient;
import com.cshop.order_service.dto.ExistingAndNonExisting;
import com.cshop.order_service.dto.InventoryResponse;
import com.cshop.order_service.dto.OrderDto;
import com.cshop.order_service.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
public class OrderController {

	private final InventoryClient inventoryClient;

	private final OrderService orderService;

	@PostMapping
	public ResponseEntity<?> placeOrder(@RequestBody OrderDto orderDto) {
		List<String> skuCodes = orderDto.getOrderItemsDto().stream().map(items -> items.getSkuCode()).toList();
		ExistingAndNonExisting inStock = inventoryClient.isInStock(skuCodes);
		if (inStock.getNonExisting().size() > 0) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(inStock.getNonExisting() + " does not exist.");
		} else {
			List<InventoryResponse> invs = inStock.getExisting().stream().filter(
					item -> item.getQuantity() < orderDto.findOrderItemDtoBySkuCode(item.getSkuCode()).getQuantity())
					.toList();
			List<String> list = invs.stream().map(obj -> obj.getSkuCode()).toList();

			if (!list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(list + " not available.");
			} else {
				this.orderService.saveOrder(orderDto);
				List<InventoryResponse> updatedQtyList = inStock.getExisting().stream().map(item -> {
					int updatedQty = item.getQuantity()
							- orderDto.findOrderItemDtoBySkuCode(item.getSkuCode()).getQuantity();
					return new InventoryResponse(item.getSkuCode(), updatedQty);
				}).toList();
				inventoryClient.updateStock(updatedQtyList);
				return ResponseEntity.status(HttpStatus.CREATED).body("Order placed succesfully");
			}
		}
	}
}
