package com.selim.hotel.restControllers;

import com.selim.hotel.config.Configuration;
import com.selim.hotel.dto.HotelDto;
import com.selim.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/hotels")

public class HotelController {
    private HotelService hotService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;


    public HotelController(HotelService hotService) {
        this.hotService = hotService;
    }

    @GetMapping("{location}")
    public ResponseEntity<HotelDto> getHotelByLocation(@PathVariable("location")
                                                      String location )
    {
        return new ResponseEntity<HotelDto>(
                hotService.getHotelByLocation(location),
                HttpStatus.OK);
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<HotelDto> getHotelByHotName(@PathVariable("name")
                                                       String name )
    {
        return new ResponseEntity<HotelDto>(
                hotService.getHotelByName(name),
                HttpStatus.OK);
    }
//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName()+" "+configuration.getEmail() );
//    }


}

