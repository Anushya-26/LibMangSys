package com.lib.dto;

import com.lib.enums.AttendanceStatus;
import com.lib.enums.EventType;

import java.time.LocalDate;

public record EventRegistrationDto(
    long memberId,
    String memberName,
    String memberEmail,
    long eventId,
    String eventTitle,
    LocalDate eventDate,
    EventType eventType,
    AttendanceStatus attendanceStatus
) {}
