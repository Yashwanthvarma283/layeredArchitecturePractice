package com.pratice.architecture.persistence.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    UUID keyId;
    //personal details
    String firstName;
    String lastName;
    LocalDate dob;
    String dept;
    //contact
    Long phoneNumber;
    String email;
}
