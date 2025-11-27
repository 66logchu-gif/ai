package com.example.demo.service

import com.google.auth.oauth2.AccessToken
import com.google.auth.oauth2.GoogleCredentials
import com.google.cloud.vertexai.VertexAI
import org.springframework.ai.chat.ChatClient
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatClient
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatOptions
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import java.util.concurrent.ConcurrentHashMap

@Service
class ChatClientProvider(
    @Value("\${spring.ai.vertex.ai.gemini.project-id}") private val projectId: String,
    @Value("\${spring.ai.vertex.ai.gemini.location}") private val location: String,
    @Value("\${spring.ai.vertex.ai.gemini.chat.options.model}") private val model: String
) {
    private val chatClientCache = ConcurrentHashMap<String, ChatClient>()

    fun getChatClient(token: String): ChatClient {
        return chatClientCache.computeIfAbsent(token) {
            createChatClient(it)
        }
    }

    private fun createChatClient(token: String): ChatClient {
        val credentials = GoogleCredentials.create(AccessToken(token, Date(Long.MAX_VALUE)))
        val vertexAI = VertexAI(projectId, location, credentials)

        return VertexAiGeminiChatClient(
            vertexAI,
            VertexAiGeminiChatOptions.builder().withModel(model).build()
        )
    }
}
