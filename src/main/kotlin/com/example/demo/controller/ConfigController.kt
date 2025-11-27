package com.example.demo.controller

import com.example.demo.model.TokenRequest
import com.example.demo.service.TokenService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/config")
class ConfigController(private val tokenService: TokenService) {

    @PostMapping("/token")
    fun setToken(@RequestBody tokenRequest: TokenRequest): ResponseEntity<Map<String, String>> {
        tokenService.setToken(tokenRequest.token)
        return ResponseEntity.ok(mapOf("message" to "Token updated successfully"))
    }
}
