package com.project.NMBs.model;

import jakarta.persistence.*;
import lombok.Data;

@Data // Lombok generates all getters setters and toString automatically!
@Entity //tells JPA this class is a database table!
@Table(name = "Doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String specialization;

    @Column(nullable = false)
    private String experience;

    @Column(nullable = false)
    private String hospital;

    @Column(nullable = false)
    private String phone;
}
