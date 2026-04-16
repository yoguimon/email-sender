package com.email.sender.repository

import com.email.sender.entity.Contact
import org.springframework.data.jpa.repository.JpaRepository

interface ContactRepository : JpaRepository<Contact, Long> {
}