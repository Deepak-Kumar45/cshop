package com.cshop.order_service.service;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.cshop.order_service.dto.OrderDto;
import com.cshop.order_service.dto.OrderItemsDto;
import com.cshop.order_service.model.Order;
import com.cshop.order_service.model.OrderItems;
import com.cshop.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private Logger logger = LoggerFactory.getLogger(getClass());

    public void saveOrder(OrderDto orderDto) {
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        List<OrderItemsDto> orderItemsDto = orderDto.getOrderItemsDto();
        List<OrderItems> orderItems = orderItemsDto.stream().map(orderItemDto -> mapDtoToOrder(orderItemDto)).toList();
        order.setOrderItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        logger.info(String.format("Order placed with id -> %s", savedOrder.getOrderNumber()));
    }

    private OrderItems mapDtoToOrder(OrderItemsDto orderItemsDto) {
        OrderItems items = new OrderItems();
        items.setPrice(orderItemsDto.getPrice());
        items.setQuantity(orderItemsDto.getQuantity());
        items.setSkuCode(orderItemsDto.getSkuCode());
        return items;
    }

}
