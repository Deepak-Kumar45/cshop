package com.cshop.order_service.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.cshop.order_service.dto.ExistingAndNonExisting;
import com.cshop.order_service.dto.InventoryResponse;


@FeignClient(name = "INVENTORY-SERVICE", path = "/api/v1/inventory")
public interface InventoryClient {
	
	@GetMapping
    public ExistingAndNonExisting isInStock(@RequestParam("sku_code") List<String> skuCodes);
	
	@PutMapping("/update-stock")
	public void updateStock(@RequestBody List<InventoryResponse> items);
	
}
