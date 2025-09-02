package com.hotel.avoris.kafka;

import com.hotel.avoris.model.HotelSearch;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;


@Component
public class KafkaProducer {

    private final KafkaTemplate<String, HotelSearch> kafkaTemplate;

    private final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);

    private String topic = "hotel_availability_searches";

    public KafkaProducer(KafkaTemplate<String, HotelSearch> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendToKafka(HotelSearch data) {
        final ProducerRecord<String, HotelSearch> record = new ProducerRecord<>(topic, data);
        CompletableFuture<SendResult<String, HotelSearch>> future = kafkaTemplate.send(record);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                logger.info(result.getProducerRecord().topic() + " - " + result.getProducerRecord().value());
            } else {
                logger.info(ex.toString());
            }
        });
    }
}
