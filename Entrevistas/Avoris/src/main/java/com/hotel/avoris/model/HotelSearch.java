package com.hotel.avoris.model;

import org.springframework.data.annotation.Id;

import java.util.List;


public record HotelSearch(
        @Id String searchId,
        String hotelId,
        String checkIn,
        String checkOut,
        List<Integer> ages
) {
}
