package com.hotel.avoris.controller;

import com.hotel.avoris.kafka.KafkaProducer;
import com.hotel.avoris.mapper.HotelSearchMapper;
import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.model.dto.HotelSearchDTO;
import com.hotel.avoris.model.dto.SearchIdDTO;
import com.hotel.avoris.model.dto.SearchResponseDTO;
import com.hotel.avoris.service.SearchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import static com.hotel.avoris.utils.DateUtils.isValidDateFormat;


@Controller
public class SearchController {

    private final SearchService service;
    private final KafkaProducer kafkaProducer;
    private final HotelSearchMapper hotelSearchMapper;

    public SearchController(SearchService service, KafkaProducer kafkaProducer, HotelSearchMapper hotelSearchMapper) {
        this.service = service;
        this.kafkaProducer = kafkaProducer;
        this.hotelSearchMapper = hotelSearchMapper;
    }

    @PostMapping("/search")
    public ResponseEntity<SearchIdDTO> addReservation(@RequestBody HotelSearchDTO hotelSearchDTO) {
        isValidDateFormat(hotelSearchDTO.checkIn());
        isValidDateFormat(hotelSearchDTO.checkOut());

        HotelSearch search = hotelSearchMapper.searchDtoToHotelSearch(hotelSearchDTO);
        kafkaProducer.sendToKafka(search);
        return new ResponseEntity<>(new SearchIdDTO(search.searchId()), HttpStatus.OK);
    }

    @GetMapping("/count")
    public ResponseEntity<SearchResponseDTO> findSearchAndCount(@RequestParam String searchId) {
        var hotelSearch = service.findSearch(searchId);
        var count = service.findSimilar(hotelSearch);
        var searchResponseDTO = hotelSearchMapper.hotelSearchToSearchResponseDto(hotelSearch, count);
        return ResponseEntity.ok(searchResponseDTO);
    }

}
