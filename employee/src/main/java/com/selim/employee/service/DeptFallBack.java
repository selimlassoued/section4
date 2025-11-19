package com.selim.employee.service;
import com.selim.employee.dto.HotelDto;
import org.springframework.stereotype.Component;

@Component
public class DeptFallBack implements APIClient {
    @Override
    public HotelDto getHotByName(String hotelname) {
        return null;
    }
}