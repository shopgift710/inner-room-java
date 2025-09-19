package com.innerroom.service.guest;

import com.innerroom.dto.Response;
import com.innerroom.entity.Event;

public interface GuestService {
    Response getAllGuests();

    Response getGuestById(String guestId);

    Response addGuest(Event event);

    Response deleteGuest(Event event);

    Response updateGuest(Event event);
}
