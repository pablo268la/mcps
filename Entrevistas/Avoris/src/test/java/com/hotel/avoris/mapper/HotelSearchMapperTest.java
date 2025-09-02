package com.hotel.avoris.mapper;

import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.model.dto.HotelSearchDTO;
import com.hotel.avoris.model.dto.SearchResponseDTO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HotelSearchMapperTest {

    private HotelSearchMapper mapper = new HotelSearchMapperImpl();

    @Test
    void searchDtoToHotelSearchTest() {
        HotelSearchDTO hotelSearchDTO = new HotelSearchDTO("hotelId", "01/01/2024", "02/01/2024", List.of(20, 40, 60));
        HotelSearch hotelSearch = mapper.searchDtoToHotelSearch(hotelSearchDTO);

        assertEquals(hotelSearchDTO.hotelId(), hotelSearch.hotelId());
        assertEquals(hotelSearchDTO.checkIn(), hotelSearch.checkIn());
        assertEquals(hotelSearchDTO.checkOut(), hotelSearch.checkOut());
        assertEquals(hotelSearchDTO.ages(), hotelSearch.ages());
        assertNotNull(hotelSearch.searchId());
    }

    @Test
    void nullSearchDtoToHotelSearchTest() {
        HotelSearchDTO hotelSearchDTO = null;
        HotelSearch hotelSearch = mapper.searchDtoToHotelSearch(hotelSearchDTO);

        assertNull(hotelSearch);
    }

    @Test
    void hotelSearchToSearchResponseDtoTest() {
        HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024", "02/01/2024", List.of(20, 40, 60));
        int count = 3;

        SearchResponseDTO searchResponseDTO = mapper.hotelSearchToSearchResponseDto(hotelSearch, count);
        assertEquals(hotelSearch.searchId(), searchResponseDTO.searchId());
        assertEquals(hotelSearch.hotelId(), searchResponseDTO.search().hotelId());
        assertEquals(hotelSearch.checkIn(), searchResponseDTO.search().checkIn());
        assertEquals(hotelSearch.checkOut(), searchResponseDTO.search().checkOut());
        assertEquals(hotelSearch.ages(), searchResponseDTO.search().ages());
        assertEquals(count, searchResponseDTO.count());
    }

    @Test
    void nullHotelSearchToSearchResponseDtoTest() {
        HotelSearch hotelSearch = null;
        int count = 3;

        SearchResponseDTO searchResponseDTO = mapper.hotelSearchToSearchResponseDto(hotelSearch, count);
        assertNull(searchResponseDTO);
    }

}