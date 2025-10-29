package com.selim.hotel.repos;

import com.selim.hotel.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel,Long> {
    Hotel findByHotLocation(String location);
    Hotel findByHotName(String name);

}
