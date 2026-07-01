package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="users") // means that this is the table name, if we do not write this, by default it would be the table with the class name
public class Users {
    @Id // means that this is the primary key
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private long Id;


}
