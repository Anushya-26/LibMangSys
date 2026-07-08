package com.lib.dao.impl;

import com.lib.config.HbmConfig;
import com.lib.dao.EventRegistrationDao;
import com.lib.dto.EventRegistrationDto;
import com.lib.enums.AttendanceStatus;
import com.lib.model.EventRegistration;
import com.lib.model.LibraryEvent;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class EventRegistrationDaoImpl implements EventRegistrationDao {

    @Override
    public List<EventRegistration> findRegistrationsForEvent(long id) {
        String jpql = """
                select er
                from EventRegistration er
                where er.event.id = ?1
                """;
        try (Session session = HbmConfig.getSessionFactory().openSession()) {
            Query<EventRegistration> query = session.createQuery(jpql, EventRegistration.class);
            query.setParameter(1, id);
            if (query.list().isEmpty())
                throw new RuntimeException("Event id: " + id + " not found");
            return query.list();
        }
    }

    @Override
    public List<EventRegistration> findNoShowsForEvent(long id) {
        String jpql = """
                select er 
                from EventRegistration er
                where er.event.id = ?1 
                and er.attendanceStatus = ?2
                """;
        try (Session session = HbmConfig.getSessionFactory().openSession()) {
            LibraryEvent libraryEvent = session.get(LibraryEvent.class, id);
            if(libraryEvent == null)
                throw new RuntimeException("Event id: " + id + " not found");
            Query<EventRegistration> query = session.createQuery(jpql, EventRegistration.class);
            query.setParameter(1, id);
            query.setParameter(2, AttendanceStatus.NO_SHOW);
            if (query.list().isEmpty())
                throw new RuntimeException("For the event id: " + id + " all members are shown");
            return query.list();
        }
    }
}
