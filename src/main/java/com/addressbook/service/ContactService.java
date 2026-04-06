package com.addressbook.service;

import com.addressbook.dto.request.ContactRequestDTO;
import com.addressbook.dto.response.ContactResponseDTO;
import com.addressbook.entity.Contact;
import com.addressbook.exception.DuplicateContactException;
import com.addressbook.repository.ContactRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

	@Autowired
	private ContactRepository repository;

	public ContactResponseDTO createContact(ContactRequestDTO c) {
		
		boolean existByName = repository.existsByFirstNameAndLastName(c.getFirstName(), c.getLastName());
		
		boolean existByPhoneNumber = repository.existsByPhoneNumber(c.getPhoneNumber());
		
		boolean existByEmail = repository.existsByEmail(c.getEmail());
		
		if (existByPhoneNumber) {
			throw new DuplicateContactException("Duplicate Phone Number");
		}
		
		if (existByEmail) {
			throw new DuplicateContactException("Duplicate Email");
		}
		
		if (existByName) {
			throw new DuplicateContactException("Contact already exists");
		}
		
		Contact contact = new Contact();
		contact.setFirstName(c.getFirstName());
		contact.setLastName(c.getLastName());
		contact.setAddress(c.getAddress());
		contact.setCity(c.getCity());
		contact.setState(c.getState());
		contact.setPhoneNumber(c.getPhoneNumber());
		contact.setZip(c.getZip());
		contact.setEmail(c.getEmail());

		Contact savedContact = repository.save(contact);

		ContactResponseDTO response = new ContactResponseDTO();
		response.setFirstName(savedContact.getFirstName());
		response.setLastName(savedContact.getLastName());
		response.setPhoneNumber(savedContact.getPhoneNumber());
		response.setMessage("Contact saved successfully");

		return response;
	}

	public List<Contact> getAllContacts() {
		return repository.findAll();
	}

	public Contact getContactById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Contact updateContact(Long id, Contact contact) {
		Contact existing = repository.findById(id).orElse(null);

		if (existing != null) {
			existing.setFirstName(contact.getFirstName());
			existing.setLastName(contact.getLastName());
			existing.setAddress(contact.getAddress());
			existing.setCity(contact.getCity());
			existing.setState(contact.getState());
			existing.setZip(contact.getZip());
			existing.setPhoneNumber(contact.getPhoneNumber());
			existing.setEmail(contact.getEmail());

			return repository.save(existing);
		}
		return null;
	}

	public void deleteContact(Long id) {
		repository.deleteById(id);
	}

	public List<Contact> getByCity(String city) {
		return repository.findByCity(city);
	}

	public List<Contact> getByState(String state) {
		return repository.findByState(state);
	}
	
	public int countByCity(String city) {
		return repository.countContactByCity(city);
	}
	
	public int countByState(String state) {
		return repository.countContactByState(state);
	}
	
	public List<Contact> sortContactByFirstName() {
		return repository.sortByFirstName();
	}
	
	public List<Contact> sortContactByCity() {
		return repository.sortByCity();
	}
	
	public List<Contact> sortContactByState() {
		return repository.sortByState();
	}
	
	public List<Contact> sortContactByZip() {
		return repository.sortByZip();
	}
}