package org.example.project.entity;


import jakarta.persistence.Id;
import lombok.Data;
import jakarta.persistence.Entity;

import javax.persistence.GeneratedValue;

@Data
@Entity
public class User {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String username;
    private String password;

}
