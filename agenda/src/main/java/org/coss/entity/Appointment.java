package org.coss.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments",schema = "agenda")
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Users user;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    private String notes;

    // getters y setters
}