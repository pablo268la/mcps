package com.hotel.avoris.model.dto;

import java.util.List;

public record HotelSearchDTO(
        String hotelId,
        String checkIn,
        String checkOut,
        List<Integer> ages
) {
}
