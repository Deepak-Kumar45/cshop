package com.cshop.order_service.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class OrderDto {
    private List<OrderItemsDto> orderItemsDto;
    
    public OrderItemsDto findOrderItemDtoBySkuCode(String skuCode) {
    	for(OrderItemsDto dto:this.orderItemsDto) {
    		if(dto.getSkuCode().equals(skuCode)) {
    			return dto;
    		}
    	}
    	return null;
    }
}
