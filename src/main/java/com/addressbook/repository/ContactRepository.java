package com.addressbook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.addressbook.entity.Contact;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByCity(String city);

    List<Contact> findByState(String state);

    Contact findByFirstNameAndLastName(String firstName, String lastName);
}