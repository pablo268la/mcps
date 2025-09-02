package com.hotel.avoris.repository;

import com.hotel.avoris.model.HotelSearch;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SearchRepository extends MongoRepository<HotelSearch, String> {

    List<HotelSearch> findAllBy(Criteria criteria);
}
