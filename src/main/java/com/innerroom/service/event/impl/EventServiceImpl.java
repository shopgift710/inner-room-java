package com.innerroom.service.event.impl;

import com.innerroom.dto.Response;
import com.innerroom.entity.Event;
import com.innerroom.repository.EventRepository;
import com.innerroom.service.event.EventService;
import com.innerroom.utilities.Constants;
import com.innerroom.utilities.CommonUtilities;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.innerroom.dto.EventStatus.ACTIVE;

@Service
public class EventServiceImpl implements EventService {

    private  final EventRepository eventRepository;

    @Autowired
    private CommonUtilities commonUtilities;


    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Response addEvent(Event event) {
        Response response =null;
        if (!eventExist(event)) {
            event.setReferenceId(commonUtilities.generateReferenceId());
            event = eventRepository.save(event);
            response = commonUtilities.setResponseBody(Constants.SUCCESS_CODE, Constants.EVENT_ADDED, event);
        }else{
            response = commonUtilities.setResponseBody(Constants.FAILURE_CODE, Constants.EVENT_EXISTS, event);
        }
        return response ;
    }

    private boolean eventExist(Event event) {
        boolean isExist = true;
        Response response = getEventById(event.getReferenceId());
        if(response.getCode() != Constants.SUCCESS_CODE) {
            isExist = false;
        }
        return  isExist;
    }

    @Override
    public Response getAllEvents() {
        Response response = null;
        List<Event> eventList = new ArrayList<>();
        eventList = eventRepository.findAll();
        response = commonUtilities.setResponseBody(Constants.SUCCESS_CODE, Constants.EVENT_FETCHED,eventList );
        return response ;
    }

    @Override
    public Response getEventById(String refernceId) {
        Response response = null;
        if(refernceId != null){
        Event event = eventRepository.findEventByReferenceId(refernceId, ACTIVE.toString());
        if (event != null &&  !event.toString().isEmpty()) {
            response = commonUtilities.setResponseBody(Constants.SUCCESS_CODE, Constants.EVENT_FETCHED_FOR_ID+ refernceId,event );
        }else{
            response = commonUtilities.setResponseBody(Constants.EVENT_NOT_FOUND_CODE, Constants.EVENT_NOT_FOUND,null );
        }
        }else{
            response = commonUtilities.setResponseBody(Constants.EVENT_ID_REQUIRED_CODE, Constants.EVENT_ID_REQUIRED,null );
        }
        return response;
    }

    @Override
    @Transactional
    public Response deleteEvent(Event event) {
        Response response = null;
        if (eventExist(event)) {
            eventRepository.deleteByReferenceId(event.getReferenceId());
            response = commonUtilities.setResponseBody(Constants.SUCCESS_CODE, Constants.EVENT_DELETED_FOR_ID + event.getId(), event.getId());
        }else{
            response = commonUtilities.setResponseBody(Constants.EVENT_NOT_FOUND_CODE, Constants.EVENT_NOT_FOUND, event);
        }
        return response;
    }

    @Override
    @Transactional
    public Response updateEvent(Event event) {
        Response response =null;
        if(eventExist(event) && event.getReferenceId() !=null && !event.getReferenceId().isEmpty()) {
            Event updatedEvent = setEvent(event);
            event = eventRepository.save(updatedEvent);
            response = commonUtilities.setResponseBody(Constants.SUCCESS_CODE, Constants.EVENT_UPDATED, event);
        }else{
            response = commonUtilities.setResponseBody(Constants.EVENT_NOT_FOUND_CODE, Constants.EVENT_NOT_FOUND, null);
        }
        return response ;
    }

    private Event setEvent(Event event) {
        Event updatedEventData = new Event();
        if(event.getTitle() != null && !event.getTitle().isEmpty() ){
            updatedEventData.setTitle(event.getTitle());
        }
        if(event.getType() != null && !event.getType().isEmpty() ){
            updatedEventData.setType(event.getType());
        }
        if(event.getStartTime() != null){
            updatedEventData.setStartTime(event.getStartTime());
        }
        if(event.getEndTime() != null ){
            updatedEventData.setEndTime(event.getEndTime());
        }
        if(event.getGuestLimit() != null ){
            updatedEventData.setGuestLimit(event.getGuestLimit());
        }
        if(event.getBudget() != null ){
            updatedEventData.setBudget(event.getBudget());
        }
        if(event.getVenueId() != null && !event.getVenueId().isEmpty() ){
            updatedEventData.setVenueId(event.getVenueId());
        }
        if(event.getStatus() != null){
            updatedEventData.setStatus(event.getStatus());
        }
        if(event.getGuests() != null && !event.getGuests().isEmpty() ){
            updatedEventData.setGuests(event.getGuests());
        }
        return  updatedEventData;
    }
}
