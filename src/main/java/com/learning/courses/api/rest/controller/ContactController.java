package com.learning.courses.api.rest.controller;

import com.learning.courses.dto.ContactDTO;
import com.learning.courses.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addContactInfo(@Valid @RequestBody ContactDTO contactDTO) {
        contactService.addContact(contactDTO);
    }
}