package com.email.sender.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.email.sender.entity.Contact
import com.email.sender.service.ContactService
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody

@RestController
@RequestMapping("/api/contacts")
class ContactController(
    private val contactService: ContactService
) {
    private val log = LoggerFactory.getLogger(ContactController::class.java)

    @PostMapping(
        consumes = ["application/json"],
        produces = ["application/json"]
    )
    fun createContact(@RequestBody contact: Contact): ResponseEntity<Contact> =
        ResponseEntity.ok(contactService.createContact(contact))

    @GetMapping
    fun getAllContacts(): ResponseEntity<List<Contact>> {
        val contacts = contactService.getAllContacts()
        return ResponseEntity.ok(contacts)
    }

    @GetMapping("/{id}")
    fun getContactById(@PathVariable id: Long): ResponseEntity<Contact> =
        ResponseEntity.ok(contactService.getContactById(id))

    @PutMapping("/{id}")
    fun updateContact(@PathVariable id: Long, @RequestBody newContact: Contact): ResponseEntity<Contact> {
        val contact = contactService.updateContact(id, newContact)
        return ResponseEntity.ok((contact))
    }

    @DeleteMapping("/{id}")
    fun deleteContact(@PathVariable id: Long): ResponseEntity<Void> {
        contactService.deleteContact(id)
        return ResponseEntity.noContent().build()
    }
}