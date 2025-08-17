package com.cshop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service", path = "/api/v1/inventory")
public interface InventoryClient {

	@GetMapping("/add/{skuCode}")
	public void addItemToInventory(@PathVariable("skuCode") String skuCode);

}
