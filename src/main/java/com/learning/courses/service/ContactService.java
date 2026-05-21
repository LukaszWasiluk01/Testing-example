package com.learning.courses.service;

import com.learning.courses.dto.ContactDTO;
import com.learning.courses.model.Contact;
import com.learning.courses.model.Person;
import com.learning.courses.repository.ContactRepository;
import com.learning.courses.repository.PersonRepository;
import com.learning.courses.exception.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    private final ContactRepository contactRepository;
    private final PersonRepository personRepository;

    public ContactService(ContactRepository contactRepository, PersonRepository personRepository) {
        this.contactRepository = contactRepository;
        this.personRepository = personRepository;
    }

    public void addContact(ContactDTO contactDTO) {
        Person person = personRepository.findById(contactDTO.getPersonId())
                .orElseThrow(() -> new EntityNotFoundException(contactDTO.getPersonId(), "Person"));
        Contact contact = new Contact(person, contactDTO.getContactType(), contactDTO.getContactValue());
        contactRepository.save(contact);
    }
}