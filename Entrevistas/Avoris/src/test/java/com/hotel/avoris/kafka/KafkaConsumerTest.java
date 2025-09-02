package com.hotel.avoris.kafka;

import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.service.SearchService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaConsumerTest {

    @Mock
    private SearchService service;

    @InjectMocks
    private KafkaConsumer kafkaConsumer;

    @Test
    void testConsume() {
        HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60));

        when(service.saveSearch(hotelSearch)).thenReturn(hotelSearch);

        kafkaConsumer.consume(hotelSearch);

        verify(service, times(1)).saveSearch(hotelSearch);
    }


}