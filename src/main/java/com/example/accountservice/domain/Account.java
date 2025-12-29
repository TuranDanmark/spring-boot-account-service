package com.example.accountservice.domain;


import jakarta.persistence.*;


@Entity
@Table(name = "accounts")
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String number;


    protected Account() {
// JPA only
    }


    public Account(String number) {
        this.number = number;
    }


    public Long getId() {
        return id;
    }


    public String getNumber() {
        return number;
    }
}