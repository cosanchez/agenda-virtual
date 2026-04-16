package org.coss.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AppointmentRequest {
    private LocalDateTime date;
    private String notes;
}
