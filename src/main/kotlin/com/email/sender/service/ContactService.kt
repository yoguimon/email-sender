package com.email.sender.service

import com.email.sender.entity.Contact

interface ContactService {
    fun createContact(contact: Contact): Contact
    fun getAllContacts(): List<Contact>
    fun getContactById(id: Long): Contact
    fun updateContact(id: Long, newContact: Contact): Contact
    fun deleteContact(id: Long)
}