package com.gatekeeper.gateway;

import com.gatekeeper.gateway.client.ManagementApiClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class SmartGatewayServiceApplicationTests {

	@MockitoBean
	private ManagementApiClient managementApiClient;

	@Test
	void contextLoads() {
	}

}
