package com.cshop.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.cshop.dto.ProductRequest;
import com.cshop.dto.ProductResponse;
import com.cshop.feignClients.InventoryClient;
import com.cshop.service.ProductService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

	private final ProductService service;

	private final InventoryClient inventoryClient;

	private final DiscoveryClient client;

	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createProduct(@RequestBody ProductRequest productDto) {
		ProductResponse product = this.service.createProduct(productDto);
		List<ServiceInstance> instances = client.getInstances("INVENTORY-SERVICE");
		instances.forEach(System.out::println);
		
		// generate skuCode for inventory
		String pid = product.getProductId();
		String suffix = pid.substring(pid.length() - 3);
		String skuCode = product.getName().replace(" ", "_").toLowerCase() + "_" + suffix;
		// Add this product in inventory with 20 quantity by default
		this.inventoryClient.addItemToInventory(skuCode);
	}

	@GetMapping
	@ResponseStatus(code = HttpStatus.OK)
	public List<ProductResponse> getProducts() {
		return this.service.getAllProducts();
	}
}
