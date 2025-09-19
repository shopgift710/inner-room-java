package com.innerroom.controller;

import com.innerroom.dto.Response;
import com.innerroom.entity.Event;
import com.innerroom.service.event.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping ("/event")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping("/getAllEvents")
    public Response getAllEvents(){
        return eventService.getAllEvents() ;
    }

    @GetMapping("/get/{id}")
    public Response getEventById(@PathVariable("id") String referenceId){
        return eventService.getEventById(referenceId) ;
    }

    @PostMapping ("/add")
    public Response addEvent(@RequestBody Event event){
        return eventService.addEvent(event) ;
    }

    @PostMapping ("/delete")
    public Response deleteEvent(@RequestBody Event event){
        return eventService.deleteEvent(event) ;
    }

    @PostMapping ("/update")
    public Response updateEvent( @RequestBody Event event){
        return eventService.updateEvent(event) ;
    }
}

