package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="users") // means that this is the table name, if we do not write this, by default it would be the table with the class name
public class Users {
    @Id // means that this is the primary key
    @GeneratedValue( strategy = GenerationType.IDENTITY)

    // those things  will represent the columns of the table
    private long Id;
    private String username;
    private String passwordHash; // only the Hash is stored, not the plain text password (handled by Bcrypt)

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
