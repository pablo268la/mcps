package com.hotel.avoris.mapper;

import com.hotel.avoris.model.HotelSearch;
import com.hotel.avoris.model.dto.HotelSearchDTO;
import com.hotel.avoris.model.dto.SearchResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper
public interface HotelSearchMapper {

    @Mapping(target = "searchId", expression = "java(java.util.UUID.randomUUID().toString())")
    HotelSearch searchDtoToHotelSearch(HotelSearchDTO hotelSearchDTO);


    @Mapping(target = "search", source = "hotelSearch", qualifiedByName = "hotelSearchToSearchDto")
    SearchResponseDTO hotelSearchToSearchResponseDto(HotelSearch hotelSearch, int count);

    @Named("hotelSearchToSearchDto")
    default HotelSearchDTO hotelSearchToSearchDto(HotelSearch hotelSearch) {
        return new HotelSearchDTO(hotelSearch.hotelId(), hotelSearch.checkIn(), hotelSearch.checkOut(), hotelSearch.ages());
    }
}
