package com.selim.employee.service;

import com.selim.employee.dto.HotelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//@FeignClient(url = "http://localhost:8081", value = "HOTEL-MICROSERVICE")
@FeignClient(name = "HOTEL-MICROSERVICE")
public interface APIClient {
    @GetMapping("api/hotels/name/{hotel-name}")
    HotelDto getHotByName(@PathVariable("hotel-name")
                               String hotelname
    );
}