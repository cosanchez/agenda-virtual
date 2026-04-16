package org.coss.repository;


import org.coss.entity.Appointment;
import org.coss.entity.AppointmentStatus;
import org.coss.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserUsername(String username);

    List<Appointment> findByStatus(AppointmentStatus status);

    List<Appointment> findByDateBetween(LocalDateTime start, LocalDateTime end);
}