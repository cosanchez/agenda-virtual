package org.coss.service;

import org.coss.dto.AppointmentRequest;
import org.coss.dto.AppointmentResponse;
import org.coss.entity.Appointment;
import org.coss.entity.AppointmentStatus;
import org.coss.entity.Users;
import org.coss.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    AppointmentRepository appointmentRepository;

    @Autowired
    private AppointmentRepository repository;

    public Appointment create(Users user, AppointmentRequest request) {
        Appointment a = new Appointment();
        a.setUser(user);
        a.setDate(request.getDate());
        a.setStatus(AppointmentStatus.PENDING);
        a.setNotes(request.getNotes());

        return repository.save(a);
    }

    public List<Appointment> getAll() {
        return repository.findAll();
    }

    public List<Appointment> getByUser(String username) {
        return repository.findByUserUsername(username);
    }

    public Appointment update(Long id, AppointmentRequest request) {
        Appointment a = repository.findById(id).orElseThrow();

        a.setDate(request.getDate());
        a.setNotes(request.getNotes());

        return repository.save(a);
    }

    public void cancel(Long id) {
        Appointment a = repository.findById(id).orElseThrow();
        a.setStatus(AppointmentStatus.CANCELLED);
        repository.save(a);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
