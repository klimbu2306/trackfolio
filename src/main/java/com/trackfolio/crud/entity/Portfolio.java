package com.trackfolio.crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Portfolio {
    // FIELDS 
    @Id
    @GeneratedValue
    private Long id; // <Long> is used for the primary key, default of null vs 0

    private String name; // name to specify type of portfolio 

    // GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
