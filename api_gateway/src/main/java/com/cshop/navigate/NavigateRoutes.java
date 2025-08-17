package com.cshop.navigate;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NavigateRoutes {

	@Bean
	RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
				.route("product_service", route -> route.path("/api/v1/product/**").uri("lb://product-service"))
				.route("inventory_service", route -> route.path("/api/v1/inventory/**").uri("lb://inventory-service"))
				.route("order_service", route -> route.path("/api/v1/order/**").uri("lb://order-service"))
				.route("discovery_service", route -> route.path("/eureka/web")
						.filters(filter -> filter.setPath("/"))
						.uri("http://localhost:8761"))
				.route("eureka_server",route->route.path("/eureka/**").uri("http://localhost:8761"))
				.build();
	}

}
