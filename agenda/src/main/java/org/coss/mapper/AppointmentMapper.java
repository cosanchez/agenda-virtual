package org.coss.mapper;

import org.coss.dto.AppointmentResponse;
import org.coss.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    AppointmentMapper INSTANCE = Mappers.getMapper(AppointmentMapper.class);

    // Mapeo individual
    AppointmentResponse toDto(Appointment appointment);
    Appointment toEntity(AppointmentResponse dto);

    // Mapeo de listas
    List<AppointmentResponse> toDtoList(List<Appointment> appointments);
    List<Appointment> toEntityList(List<AppointmentResponse> dtos);
}
