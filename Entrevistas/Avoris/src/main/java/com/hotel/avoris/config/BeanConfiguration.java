package com.hotel.avoris.config;

import com.hotel.avoris.mapper.HotelSearchMapper;
import com.hotel.avoris.mapper.HotelSearchMapperImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public HotelSearchMapper hotelSearchMapper() {
        return new HotelSearchMapperImpl();
    }
}
