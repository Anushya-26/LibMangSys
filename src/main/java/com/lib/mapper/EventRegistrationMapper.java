package com.lib.mapper;

import com.lib.dto.EventRegistrationDto;
import com.lib.model.EventRegistration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EventRegistrationMapper {
    public List<EventRegistrationDto> mapEntityToDto(List<EventRegistration> eventRegistration) {
        List<EventRegistrationDto> dtoList = new ArrayList<>();
        for(EventRegistration er : eventRegistration ) {
            EventRegistrationDto dto = new EventRegistrationDto(
                    er.getMember().getId(),
                    er.getMember().getName(),
                    er.getMember().getEmail(),
                    er.getEvent().getId(),
                    er.getEvent().getTitle(),
                    LocalDate.parse(er.getEvent().getEventDate().toString().split("T")[0]),
                    er.getEvent().getEventType(),
                    er.getAttendanceStatus()
            );
            dtoList.add(dto);
        }
        return dtoList;
    }

}
