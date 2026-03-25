package com.spring.mvc.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stdno")
    private Long number;

    @Column(name = "stdname")
    @NotBlank(message = "Name is required")
    private String name;

    @Column(name = "program")
    @NotBlank(message = "Program is required")
    private String programName;

    @Column(name = "email")
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    // Getters and Setters
    public Long getNumber() { return number; }
    public void setNumber(Long number) { this.number = number; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
