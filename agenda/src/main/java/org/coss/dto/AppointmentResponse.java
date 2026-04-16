package org.coss.dto;


import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AppointmentResponse {
    private Long id;
    private LocalDateTime date;
    private String status;
    private String paymentStatus;
}
