package com.lib.controller;

import com.lib.dto.EventRegistrationDto;
import com.lib.model.EventRegistration;
import com.lib.service.EventRegistrationService;

import java.util.List;

public class EventRegistrationController {
    private final EventRegistrationService eventRegistrationService = new EventRegistrationService();
    public List<EventRegistrationDto> findRegistrationsForEvent(long id) {
        return eventRegistrationService.findRegistrationsForEvent(id);
    }

    public List<EventRegistration> findNoShowsForEvent(long id) {
        return eventRegistrationService.findNoShowsForEvent(id);
    }
}
