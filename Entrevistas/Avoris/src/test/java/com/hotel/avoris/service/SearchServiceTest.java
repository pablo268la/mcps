package com.hotel.avoris.service;

import com.hotel.avoris.exception.NoSuchSearchException;
import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.repository.SearchRepository;
import com.mongodb.MongoInterruptedException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.query.Criteria;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private SearchRepository searchRepository;

    @InjectMocks
    private SearchService service;

    private HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024",
            "02/01/2024", List.of(20, 40, 60));

    @Test
    void givenHotelSearch_whenSavingToRepo_thenHotelSearchIsSavedAndReturned() {
        when(searchRepository.save(hotelSearch)).thenReturn(hotelSearch);

        HotelSearch returnedSearch = service.saveSearch(hotelSearch);

        assertEquals(hotelSearch, returnedSearch);
        verify(searchRepository, times(1)).save(hotelSearch);
    }

    @Test
    void givenHotelSearch_whenErrorInRepo_thenMongoErrorIsThrown() {
        when(searchRepository.save(hotelSearch)).thenThrow(MongoInterruptedException.class);

        assertThrows(MongoInterruptedException.class, () -> service.saveSearch(hotelSearch));
        verify(searchRepository, times(1)).save(hotelSearch);
    }

    @Test
    void givenSearchId_whenSearching_thenHotelSearchIsReturned() {
        when(searchRepository.findById(hotelSearch.searchId())).thenReturn(Optional.of(hotelSearch));

        HotelSearch returnedSearch = service.findSearch(hotelSearch.searchId());

        assertEquals(hotelSearch, returnedSearch);
        verify(searchRepository, times(1)).findById(hotelSearch.searchId());
    }

    @Test
    void givenSearchIdNotInBD_whenSearching_thenNoSuchSearchExceptionIsThrown() {
        when(searchRepository.findById(hotelSearch.searchId())).thenReturn(Optional.empty());

        assertThrows(NoSuchSearchException.class, () -> service.findSearch(hotelSearch.searchId()));
        verify(searchRepository, times(1)).findById(hotelSearch.searchId());
    }

    @Test
    void givenHotelSearch_whenSearchingForSimilar_thenCountIsReturned() {
        when(searchRepository.findAllBy(any())).thenReturn(List.of(hotelSearch, hotelSearch));

        int count = service.findSimilar(hotelSearch);

        Criteria expectedCriteria = new Criteria("hotelId").is(hotelSearch.hotelId())
                .and("checkIn").is(hotelSearch.checkOut())
                .and("checkOut").is(hotelSearch.checkOut())
                .and("ages").all(hotelSearch.ages());

        assertEquals(2, count);
        verify(searchRepository, times(1)).findAllBy(expectedCriteria);
    }


}