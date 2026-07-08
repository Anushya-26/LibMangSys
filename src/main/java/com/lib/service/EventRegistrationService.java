package com.lib.service;

import com.lib.dao.EventRegistrationDao;
import com.lib.dao.impl.EventRegistrationDaoImpl;
import com.lib.dto.EventRegistrationDto;
import com.lib.mapper.EventRegistrationMapper;
import com.lib.model.EventRegistration;

import java.util.List;

public class EventRegistrationService {
    private final EventRegistrationDao eventRegistrationDao = new EventRegistrationDaoImpl();
    private final EventRegistrationMapper eventRegistrationMapper = new EventRegistrationMapper();
    public List<EventRegistrationDto> findRegistrationsForEvent(long id) {
        try {
            List<EventRegistration> eventRegistrationList = eventRegistrationDao.findRegistrationsForEvent(id);
            List<EventRegistrationDto> registrationDto = eventRegistrationMapper.mapEntityToDto(eventRegistrationList);
            return registrationDto;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }


    }

    public List<EventRegistration> findNoShowsForEvent(long id) {
        return eventRegistrationDao.findNoShowsForEvent(id);
    }
}
