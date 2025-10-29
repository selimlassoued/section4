package com.selim.hotel.service;

import com.selim.hotel.dto.HotelDto;
import com.selim.hotel.entities.Hotel;
import com.selim.hotel.repos.HotelRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class HotelServiceImpl implements HotelService {

    private HotelRepository hotRepo;

    @Override
    public HotelDto getHotelByLocation(String location) {
        Hotel dep = hotRepo.findByHotLocation(location);
        HotelDto hotDto = new HotelDto(
                dep.getId(),
                dep.getHotName(),
                dep.getHotLocation()
        );
        return hotDto;
    }

    @Override
    public HotelDto getHotelByName(String name) {
        Hotel hot = hotRepo.findByHotName(name);
        HotelDto hotDto = new HotelDto(
                hot.getId(),
                hot.getHotName(),
                hot.getHotLocation()
        );
        return hotDto;
    }
}