package org.coss.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "roles",schema = "agenda")
@Data
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    // getters y setters
}