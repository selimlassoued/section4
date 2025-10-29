package com.selim.hotel;

import com.selim.hotel.entities.Hotel;
import com.selim.hotel.repos.HotelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HotelMicroserviceApplication {


    public static void main(String[] args) {
        SpringApplication.run(HotelMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(HotelRepository hotelRepository) {
        return args -> {
            hotelRepository.save(Hotel.builder()
                    .hotName("Mouradi")
                    .hotLocation("Benzart")
                    .build());
            hotelRepository.save(Hotel.builder()
                    .hotName("Movempic")
                    .hotLocation("Hammamet")
                    .build());
        };
    }
}
