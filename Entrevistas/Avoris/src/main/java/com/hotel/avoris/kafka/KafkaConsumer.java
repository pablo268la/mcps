package com.hotel.avoris.kafka;

import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.service.SearchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

    private final SearchService service;

    public KafkaConsumer(SearchService service) {
        this.service = service;
    }

    @KafkaListener(topics = "hotel_availability_searches", groupId = "avoris")
    public void consume(HotelSearch hotelSearch) {
        logger.info("Message received: {}", hotelSearch.toString());
        service.saveSearch(hotelSearch);
    }
}
