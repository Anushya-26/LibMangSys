package com.lib.dao;

import com.lib.dto.EventRegistrationDto;
import com.lib.model.EventRegistration;

import java.util.List;

public interface EventRegistrationDao {

    List<EventRegistration> findRegistrationsForEvent(long id);

    List<EventRegistration> findNoShowsForEvent(long id);
}
