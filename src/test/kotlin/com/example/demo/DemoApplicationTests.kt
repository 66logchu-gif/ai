package com.example.demo

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.ai.chat.ChatClient
import org.springframework.boot.test.mock.mockito.MockBean

@SpringBootTest
class DemoApplicationTests {

	@MockBean
	private lateinit var chatClient: ChatClient

	@Test
	fun contextLoads() {
	}

}
