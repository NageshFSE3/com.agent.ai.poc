package com.agent.ai.poc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AgentPocApplicationTests {

	@Test
	void contextLoads() {
	}
	
	@Test
	void mainDoesNotThrow() {
		Assertions.assertDoesNotThrow(() -> AgentPocApplication.main(new String[] {}));
	}
}
