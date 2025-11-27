package com.example.demo.controller

import com.example.demo.model.DocumentRequest
import com.example.demo.model.DocumentResponse
import com.example.demo.service.ChatClientProvider
import com.example.demo.service.TokenService
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/document")
class DocumentController(
    private val tokenService: TokenService,
    private val chatClientProvider: ChatClientProvider
) {
    companion object {
        private val logger = LoggerFactory.getLogger(DocumentController::class.java)
    }

    @PostMapping("/process")
    fun processDocument(@RequestBody request: DocumentRequest): ResponseEntity<DocumentResponse> {
        val token = tokenService.getToken()
            ?: return ResponseEntity.status(401).body(DocumentResponse("Error: Gemini token not configured."))

        try {
            val chatClient = chatClientProvider.getChatClient(token)

            val prompt = """
                Translate the following Markdown text into ${request.targetLanguage}.
                After translating, please polish the text to make it more fluent, clear, and professional.
                Ensure that the original Markdown formatting (headings, lists, bold text, etc.) is perfectly preserved in the final output.

                Here is the text to process:
                ---
                ${request.markdownText}
                ---
            """.trimIndent()

            val response = chatClient.call(prompt)

            return ResponseEntity.ok(DocumentResponse(response))

        } catch (e: Exception) {
            logger.error("Error processing document with Gemini API", e)
            return ResponseEntity.status(500).body(DocumentResponse("Error: Failed to communicate with Gemini API."))
        }
    }
}
