package com.addressbook.controller;

import com.addressbook.dto.request.ContactRequestDTO;
import com.addressbook.dto.response.ContactResponseDTO;
import com.addressbook.entity.Contact;
import com.addressbook.service.ContactService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactService service;

    @PostMapping("/addContact")
    public ContactResponseDTO createContact(@RequestBody ContactRequestDTO contact) {
        return service.createContact(contact);
    }

    @GetMapping("/getContacts")
    public List<Contact> getAllContacts() {
        return service.getAllContacts();
    }

    @GetMapping("/getContact/{id}")
    public Contact getContactById(@PathVariable Long id) {
        return service.getContactById(id);
    }

    @PutMapping("/editContact/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact contact) {
        return service.updateContact(id, contact);
    }

    @DeleteMapping("/deleteContact/{id}")
    public void deleteContact(@PathVariable Long id) {
        service.deleteContact(id);
    }

    @GetMapping("/city/searchContact/{city}")
    public List<Contact> getContactsByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @GetMapping("/state/searchContact/{state}")
    public List<Contact> getContactsByState(@PathVariable String state) {
        return service.getByState(state);
    }
    
    @GetMapping("/city/countContacts/{city}")
    public int countByCity(@PathVariable String city) {
    	return service.countByCity(city);
    }
    
    @GetMapping("/state/countContacts/{state}")
    public int countByState(@PathVariable String state) {
    	return service.countByState(state);
    }
    
    @GetMapping("/sortByFirstName")
    public List<Contact> sortContactByFirstName() {
    	return service.sortContactByFirstName();
    }
    
    @GetMapping("/sortByCity")
    public List<Contact> sortContactByCity() {
    	return service.sortContactByCity();
    }
    
    @GetMapping("/sortByState")
    public List<Contact> sortContactByState() {
    	return service.sortContactByState();
    }
    
    @GetMapping("/sortByZip")
    public List<Contact> sortContactByZip() {
    	return service.sortContactByZip();
    }
}