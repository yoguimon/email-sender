package com.email.sender.service

import com.email.sender.entity.Contact
import com.email.sender.repository.ContactRepository
import org.springframework.stereotype.Service

@Service
class ContactServiceImp(
    private val contactRepository: ContactRepository
    ) : ContactService {

    override fun createContact(contact: Contact): Contact =
        contactRepository.save(contact)

    override fun getAllContacts(): List<Contact> =
        contactRepository.findAll();

    override fun getContactById(id: Long): Contact =
        contactRepository.findById(id).orElseThrow { NoSuchElementException("Contact not found with id: $id") }

    override fun updateContact(id: Long, newContact: Contact): Contact {
        val contact = contactRepository.findById(id).orElseThrow{
            NoSuchElementException("Contact not found with id: $id") }

        contact.name = newContact.name
        contact.email = newContact.email

        return contactRepository.save(contact)
    }

    override fun deleteContact(id: Long) {
        val contact = contactRepository.findById(id).orElseThrow{
            NoSuchElementException("Contact not found with id: $id") }
        contactRepository.delete(contact)
    }

}