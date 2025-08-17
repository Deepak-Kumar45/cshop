package com.cshop.inventory_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.cshop.inventory_service.dto.ExistingAndNonExisting;
import com.cshop.inventory_service.dto.InventoryResponse;
import com.cshop.inventory_service.service.InventoryService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

	private final InventoryService inventoryService;

	@GetMapping
	@ResponseStatus(code = HttpStatus.OK)
	public ExistingAndNonExisting isInStock(@RequestParam("sku_code") List<String> skuCodes) {
		return this.inventoryService.isInStock(skuCodes);
	}

	@GetMapping("/add/{skuCode}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void addItemToInventory(@PathVariable("skuCode") String skuCode,HttpServletRequest request) {
		System.out.println("Request is coming from -> "+request.getLocalAddr()+":"+request.getLocalPort());
		this.inventoryService.addNewProduct(skuCode);
	}

	@PutMapping("/update-stock")
	@ResponseStatus(code = HttpStatus.OK)
	public void updateStock(@RequestBody List<InventoryResponse> items,HttpServletRequest request) {
		System.out.println("Request is coming from -> "+request.getLocalAddr()+":"+request.getLocalPort());
		for(InventoryResponse item:items)
			this.inventoryService.updateStock(item.getSkuCode(), item.getQuantity());
	}

}
