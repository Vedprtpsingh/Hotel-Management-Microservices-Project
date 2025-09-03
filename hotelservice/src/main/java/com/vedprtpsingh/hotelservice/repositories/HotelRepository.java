package com.vedprtpsingh.hotelservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vedprtpsingh.hotelservice.entites.Hotel;

public interface HotelRepository  extends JpaRepository<Hotel,String> {
}
