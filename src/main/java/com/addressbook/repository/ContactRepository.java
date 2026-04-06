package com.addressbook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.addressbook.entity.Contact;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

	List<Contact> findByCity(String city);

	List<Contact> findByState(String state);

	Contact findByFirstNameAndLastName(String firstName, String lastName);

	boolean existsByFirstNameAndLastName(String firstName, String lastName);
	
	boolean existsByPhoneNumber(String phoneNumber);
	
	boolean existsByEmail(String email);
	
	int countContactByCity(String city);
	
	int countContactByState(String state);
	
	@Query("SELECT c FROM Contact c ORDER BY c.firstName ASC")
	List<Contact> sortByFirstName();
	
	@Query("SELECT c FROM Contact c ORDER BY c.city ASC")
	List<Contact> sortByCity();
	
	@Query("SELECT c FROM Contact c ORDER BY c.state ASC")
	List<Contact> sortByState();
	
	@Query("SELECT c FROM Contact c ORDER BY c.zip ASC")
	List<Contact> sortByZip();
}