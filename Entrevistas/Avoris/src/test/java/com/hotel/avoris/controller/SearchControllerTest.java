package com.hotel.avoris.controller;

import com.hotel.avoris.exception.InvalidDateFormatException;
import com.hotel.avoris.kafka.KafkaProducer;
import com.hotel.avoris.mapper.HotelSearchMapper;
import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.model.dto.HotelSearchDTO;
import com.hotel.avoris.model.dto.SearchIdDTO;
import com.hotel.avoris.model.dto.SearchResponseDTO;
import com.hotel.avoris.service.SearchService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchControllerTest {

    @Mock
    private SearchService service;
    @Mock
    private KafkaProducer kafkaProducer;
    @Mock
    private HotelSearchMapper hotelSearchMapper;
    @InjectMocks
    private SearchController searchController;

    @Test
    void givenReservation_whenAddThroughController_thenReturn200() {
        HotelSearchDTO hotelSearchDTO = new HotelSearchDTO("hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60));
        HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60));

        when(hotelSearchMapper.searchDtoToHotelSearch(hotelSearchDTO)).thenReturn(hotelSearch);

        ResponseEntity<SearchIdDTO> response = searchController.addReservation(hotelSearchDTO);

        assertEquals(hotelSearch.searchId(), response.getBody().searchId());
        assertEquals(HttpStatusCode.valueOf(200), response.getStatusCode());

        verify(hotelSearchMapper, times(1)).searchDtoToHotelSearch(hotelSearchDTO);
        verify(kafkaProducer, times(1)).sendToKafka(hotelSearch);

    }

    @Test
    void givenIncorrectReservation_whenAddThroughController_thenThrowsException() {
        HotelSearchDTO hotelSearchDTO = new HotelSearchDTO("hotelId", "01-01-2024",
                "02-01-2024", List.of(20, 40, 60));

        assertThrows(InvalidDateFormatException.class, () -> searchController.addReservation(hotelSearchDTO));
    }

    @Test
    void givenSearchId_whenSearchThroughController_thenReturnSearchAndCount() {
        HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60));
        SearchResponseDTO searchResponseDTO = new SearchResponseDTO("searchId", new HotelSearchDTO("hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60)), 2);

        when(service.findSearch("searchId")).thenReturn(hotelSearch);
        when(service.findSimilar(hotelSearch)).thenReturn(2);
        when(hotelSearchMapper.hotelSearchToSearchResponseDto(hotelSearch, 2)).thenReturn(searchResponseDTO);

        ResponseEntity<SearchResponseDTO> response = searchController.findSearchAndCount("searchId");

        assertEquals(HttpStatusCode.valueOf(200), response.getStatusCode());
        assertEquals(searchResponseDTO, response.getBody());

        verify(service, times(1)).findSearch("searchId");
        verify(service, times(1)).findSimilar(hotelSearch);
        verify(hotelSearchMapper, times(1)).hotelSearchToSearchResponseDto(hotelSearch, 2);

    }
}