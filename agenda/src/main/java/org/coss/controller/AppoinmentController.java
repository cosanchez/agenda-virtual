package org.coss.controller;

import jakarta.annotation.security.RolesAllowed;
import org.coss.dto.AppointmentRequest;
import org.coss.dto.AppointmentResponse;
import org.coss.entity.Appointment;
import org.coss.entity.Users;
import org.coss.mapper.AppointmentMapper;
import org.coss.repository.AppointmentRepository;
import org.coss.service.AppointmentService;
import org.coss.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppoinmentController {

    @Autowired
    UserService userService;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    AppointmentMapper appointmentMapper;

    @PostMapping
    public AppointmentResponse create(
            @RequestBody AppointmentRequest request,
            Authentication auth) {

        Users user = userService.findByUsername(auth.getName()).orElseThrow();

        return appointmentMapper.toDto(appointmentService.create(user, request));
    }

    // ✅ Ver MIS citas
    @GetMapping("/me")
    public List<AppointmentResponse> myAppointments(Authentication auth) {
        return appointmentMapper.toDtoList(appointmentService.getByUser(auth.getName()));
    }

    // ✅ Ver TODAS (admin)
    @GetMapping
    //@RolesAllowed({Roles.ADMIN,Roles.EMPLOYEE})
    public List<AppointmentResponse> all() {
        return appointmentMapper.toDtoList(appointmentService.getAll());
    }

    // ✅ Actualizar
    @PutMapping("/{id}")
    public AppointmentResponse update(
            @PathVariable Long id,
            @RequestBody AppointmentRequest request) {

        return appointmentMapper.toDto(appointmentService.update(id, request));
    }

    // ✅ Cancelar
    @PutMapping("/{id}/cancel")
    public void cancel(@PathVariable Long id) {
        appointmentService.cancel(id);
    }

    // ✅ Eliminar
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        appointmentService.delete(id);
    }

//    @PostMapping("/appointments")
//    public AppointmentResponse create(
//            @RequestBody AppointmentRequest request,
//            Authentication authentication) {
//
//        String username = authentication.getName();
//
//        Users user = userService.findByUsername(username)
//                .orElseThrow();
//
//        Appointment appointment = appointmentService.create(user, request);
//
//        return appointmentMapper.toDto(appointment);
//    }
}
