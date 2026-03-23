package com.sidharth.contacthub.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Marks this class as a database table
@Table(name = "contacts") // Name of the table in PostgreSQL
@Data // Lombok: Generates getters, setters, toString, etc.
@NoArgsConstructor // Lombok: Generates a zero-argument constructor
@AllArgsConstructor // Lombok: Generates a constructor with all fields
public class Contact {

    @Id // Marks this as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments ID
    private Long id;

    private String name;
    private String email;
    private String phone;
}