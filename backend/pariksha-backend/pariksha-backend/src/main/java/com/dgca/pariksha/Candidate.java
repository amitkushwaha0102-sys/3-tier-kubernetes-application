package com.dgca.pariksha;

import jakarta.persistence.*;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String computerNumber;

    public Candidate() {
    }

    public Candidate(String name, String email, String computerNumber) {
        this.name = name;
        this.email = email;
        this.computerNumber = computerNumber;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getComputerNumber() {
        return computerNumber;
    }
}
