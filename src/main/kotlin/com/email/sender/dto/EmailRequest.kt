package com.email.sender.dto

import lombok.Getter
import lombok.Setter

@Getter
@Setter
class EmailRequest(
    val user_id: Int,
    val subject: String,
    val body: String,
    val emails: List<String>
)