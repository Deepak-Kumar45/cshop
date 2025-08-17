package com.cshop.order_service.config;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.loadbalancer.core.ReactorLoadBalancer;
import org.springframework.cloud.loadbalancer.core.RoundRobinLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class InventoryAppConfig {

	@Bean
	ReactorLoadBalancer<ServiceInstance> roundRobinLoadBalancer(Environment environment,
			LoadBalancerClientFactory factory) {

		String serviceName = "INVENTORY-SERVICE";

		return new RoundRobinLoadBalancer(factory.getLazyProvider(serviceName, ServiceInstanceListSupplier.class),
				serviceName);
	}

}
