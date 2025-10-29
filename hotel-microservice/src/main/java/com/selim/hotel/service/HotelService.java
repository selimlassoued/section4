package com.selim.hotel.service;

import com.selim.hotel.dto.HotelDto;

public interface HotelService {
    HotelDto getHotelByLocation(String location);
    HotelDto getHotelByName(String name);
}
