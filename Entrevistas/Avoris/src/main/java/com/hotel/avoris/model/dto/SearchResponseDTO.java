package com.hotel.avoris.model.dto;

public record SearchResponseDTO(
        String searchId,
        HotelSearchDTO search,
        int count
) {
}
