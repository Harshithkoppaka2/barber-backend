package com.barber.barber.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int uid;
    String firstname;
    String lastname;
    private String uemail;

}
