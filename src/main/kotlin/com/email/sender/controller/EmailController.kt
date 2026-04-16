package com.email.sender.controller

import com.email.sender.dto.EmailRequest
import com.email.sender.service.EmailService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/emails")
class EmailController(
    private val emailService: EmailService
) {
    @PostMapping("/send")
    fun sendMessage(@RequestBody emailRequest: EmailRequest): ResponseEntity<String> =
        ResponseEntity.ok("Email sent successfully")

    @GetMapping("/dashboard")
    fun getInformation(): ResponseEntity<String> =
        ResponseEntity.ok("Email dashboard information")
}