package com.cshop.inventory_service.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.cshop.inventory_service.dto.ExistingAndNonExisting;
import com.cshop.inventory_service.dto.InventoryResponse;
import com.cshop.inventory_service.model.Inventory;
import com.cshop.inventory_service.repository.InventoryRepo;
import com.cshop.inventory_service.util.InventoryUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

	private final InventoryRepo inventoryRepo;

	private Logger logger = LoggerFactory.getLogger(getClass());

	public ExistingAndNonExisting isInStock(List<String> skuCodes) {
		List<Inventory> invs = this.inventoryRepo.findBySkuCodeIn(skuCodes);
		List<InventoryResponse> invResp = invs.stream().map(inv -> mapInvToInvResp(inv)).toList();
		List<String> existingCodes = invResp.stream().map(r -> r.getSkuCode()).toList();
		List<String> nonExistingCodes = skuCodes.stream().filter(code -> !existingCodes.contains(code)).toList();
		ExistingAndNonExisting map = new ExistingAndNonExisting();
		map.setExisting(invResp);
		map.setNonExisting(nonExistingCodes);
		return map;
	}

	private InventoryResponse mapInvToInvResp(Inventory inv) {
		return InventoryResponse.builder().skuCode(inv.getSkuCode()).quantity(inv.getQuantity()).build();
	}

	public void addNewProduct(String skuCode) {
		Optional<Inventory> oldItem = this.inventoryRepo.findBySkuCode(skuCode);
		if (!oldItem.isPresent()) {
			Inventory inventory = Inventory.builder().id(UUID.randomUUID().toString())
					.quantity(InventoryUtil.DEFAULT_ITEM_QUANTITY).skuCode(skuCode).build();
			inventoryRepo.save(inventory);
			logger.info("New item add to inventory as " + skuCode);
		}
	}

	public Inventory getInventoryById(String id) {
		return this.inventoryRepo.findById(id).get();
	}

	public void updateStock(String skuCode, Integer qty) {
		Optional<Inventory> oldItem = this.inventoryRepo.findBySkuCode(skuCode);
		if(oldItem.isPresent()) {
			Inventory newItem=Inventory.builder().id(oldItem.get().getId()).skuCode(skuCode).quantity(qty).build();
			this.inventoryRepo.save(newItem);
			logger.info("Quantity updated for " + skuCode);
		}
	}
}
