package com.example.demo.controller

import com.example.demo.model.ChatRequest
import com.example.demo.model.ChatResponse
import com.example.demo.service.ChatClientProvider
import com.example.demo.service.TokenService
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
class ChatController(
    private val tokenService: TokenService,
    private val chatClientProvider: ChatClientProvider
) {
    companion object {
        private val logger = LoggerFactory.getLogger(ChatController::class.java)
    }

    @PostMapping("/chat")
    fun chat(@RequestBody chatRequest: ChatRequest): ResponseEntity<ChatResponse> {
        val token = tokenService.getToken()
            ?: return ResponseEntity.status(401).body(ChatResponse("Error: Gemini token not configured."))

        try {
            val chatClient = chatClientProvider.getChatClient(token)
            val response = chatClient.call(chatRequest.message)
            return ResponseEntity.ok(ChatResponse(response))
        } catch (e: Exception) {
            logger.error("Error communicating with Gemini API", e)
            return ResponseEntity.status(500).body(ChatResponse("Error: Failed to communicate with Gemini API."))
        }
    }
}
