package com.example.demo.model

data class TokenRequest(val token: String)
data class ChatRequest(val message: String)
data class ChatResponse(val message: String)
data class DocumentRequest(val markdownText: String, val targetLanguage: String)
data class DocumentResponse(val processedText: String)
