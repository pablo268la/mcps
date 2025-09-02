package com.hotel.avoris.kafka;

import com.hotel.avoris.model.HotelSearch;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaProducerTest {

    @Mock
    private KafkaTemplate<String, HotelSearch> kafkaTemplate;

    @InjectMocks
    private KafkaProducer kafkaProducer;

    private String topic = "hotel_availability_searches";


    @Test
    void testSendToKafka() {
        HotelSearch hotelSearch = new HotelSearch("searchId", "hotelId", "01/01/2024",
                "02/01/2024", List.of(20, 40, 60));

        ProducerRecord<String, HotelSearch> record = new ProducerRecord<>(topic, hotelSearch);

        CompletableFuture<SendResult<String, HotelSearch>> future = new CompletableFuture<SendResult<String, HotelSearch>>();
        when(kafkaTemplate.send(record)).thenReturn(future);

        kafkaProducer.sendToKafka(hotelSearch);

        verify(kafkaTemplate, times(1)).send(record);
    }
}