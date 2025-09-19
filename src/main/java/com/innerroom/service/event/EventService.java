package com.innerroom.service.event;

import com.innerroom.dto.Response;
import com.innerroom.entity.Event;


public interface EventService {

    Response addEvent(Event event);

    Response getAllEvents();

    Response getEventById(String referenceId);

    Response deleteEvent(Event events);

    Response updateEvent(Event event);
}

