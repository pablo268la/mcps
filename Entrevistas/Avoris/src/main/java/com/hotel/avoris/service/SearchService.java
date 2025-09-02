package com.hotel.avoris.service;

import com.hotel.avoris.exception.NoSuchSearchException;
import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.repository.SearchRepository;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

@Service
public class SearchService {

    private final SearchRepository searchRepository;

    public SearchService(SearchRepository searchRepository) {
        this.searchRepository = searchRepository;
    }

    public HotelSearch saveSearch(HotelSearch hotelSearch) {
        return searchRepository.save(hotelSearch);
    }

    public HotelSearch findSearch(String searchId) {
        return searchRepository.findById(searchId).orElseThrow(NoSuchSearchException::new);
    }

    public int findSimilar(HotelSearch hotelSearch) {
        Criteria criteria = new Criteria("hotelId").is(hotelSearch.hotelId())
                .and("checkIn").is(hotelSearch.checkOut())
                .and("checkOut").is(hotelSearch.checkOut())
                .and("ages").all(hotelSearch.ages());
        return searchRepository.findAllBy(criteria).size();
    }

}
