package com.dell.cloud.gateway.apigateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
class ApigatewayApplicationTests {

	@Autowired
	private LoadBalancerClient loadBalancer;

	@Test
	void testLB() {
	    ServiceInstance instance = loadBalancer.choose("userservice");
	    System.out.println("apigateway------>"+instance.getUri());
	}

}
