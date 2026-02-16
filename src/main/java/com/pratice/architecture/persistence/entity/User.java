package com.pratice.architecture.persistence.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    UUID keyId;
    //personal details
    String firstName;
    String lastName;
    LocalDate dob;
    //Collage details
    Long regNo;
    String dept;
    //contact
    Long phoneNumber;
    String email;
}
