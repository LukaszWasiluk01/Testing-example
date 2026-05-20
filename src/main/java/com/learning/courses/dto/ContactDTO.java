package com.learning.courses.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ContactDTO {

    @NotNull(message = "Person ID cannot be null")
    private Long personId;

    @NotBlank(message = "Contact type cannot be empty")
    private String contactType;

    @NotBlank(message = "Contact value cannot be empty")
    private String contactValue;

    public ContactDTO() {}

    public ContactDTO(Long personId, String contactType, String contactValue) {
        this.personId = personId;
        this.contactType = contactType;
        this.contactValue = contactValue;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public String getContactType() {
        return contactType;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public String getContactValue() {
        return contactValue;
    }

    public void setContactValue(String contactValue) {
        this.contactValue = contactValue;
    }
}