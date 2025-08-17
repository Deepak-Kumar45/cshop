package com.cshop.inventory_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	// @Bean
	// public CommandLineRunner loadData(InventoryRepo repo) {
	// return args -> {
	// List<Inventory> prods = List.of(
	// Inventory.builder().skuCode("dot_n_key_02").quantity(10).build(),
	// Inventory.builder().skuCode("cetaphil_01").quantity(28).build(),
	// Inventory.builder().skuCode("deconstruct_02").quantity(12).build(),
	// Inventory.builder().skuCode("mixer_029").quantity(44).build(),
	// Inventory.builder().skuCode("milton_002").quantity(3).build());
	// repo.saveAll(prods);
	// };
	// }

}
