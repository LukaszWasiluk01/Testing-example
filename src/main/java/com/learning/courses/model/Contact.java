package com.learning.courses.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "contact_details")
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Setter
    @Getter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person student;

    @Setter
    @Getter
    @Column(nullable = false)
    private String contactType;

    @Setter
    @Getter
    @Column(nullable = false)
    private String contactValue;

    public Contact() {}

    public Contact(Person student, String contactType, String contactValue) {
        this.student = student;
        this.contactType = contactType;
        this.contactValue = contactValue;
    }
}