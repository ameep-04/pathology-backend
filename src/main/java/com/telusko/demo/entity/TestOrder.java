package com.telusko.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class TestOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;
    private String phone;

    private LocalDate orderDate;
    private String orderNumber;

    private String resultValue;
    private String technicianNotes;
    private boolean completed = false;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private TestMaster test;
}
