package com.innerroom.controller;

import com.innerroom.dto.Response;
import com.innerroom.entity.Event;
import com.innerroom.service.guest.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/guest")
public class GuestController {

    @Autowired
    GuestService guestService;


    @GetMapping("/getAllGuests")
    public Response getAllGuests(){
        return guestService.getAllGuests() ;
    }

    @GetMapping("/get/{id}")
    public Response getGuestById(@PathVariable("id") String guestId){
        return guestService.getGuestById(guestId) ;
    }

    @PostMapping("/add")
    public Response addGuest(@RequestBody Event event){
        return guestService.addGuest(event) ;
    }

    @PostMapping ("/delete")
    public Response deleteGuest(@RequestBody Event event){
        return guestService.deleteGuest(event) ;
    }

    @PostMapping ("/update")
    public Response updateGuest( @RequestBody Event event){
        return guestService.updateGuest(event) ;
    }
}
