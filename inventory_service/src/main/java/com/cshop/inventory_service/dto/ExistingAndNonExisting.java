package com.cshop.inventory_service.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExistingAndNonExisting {
	private List<InventoryResponse> existing;
	private List<String> nonExisting;
	
}
