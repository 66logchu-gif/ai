package com.example.demo.service

import org.springframework.stereotype.Service

@Service
class TokenService {

    private var geminiToken: String? = null

    fun setToken(token: String) {
        this.geminiToken = token
    }

    fun getToken(): String? {
        return this.geminiToken
    }
}
