package com.vedprtpsingh.ratingservice.repositort;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vedprtpsingh.ratingservice.entities.Rating;

public interface RatingRepository extends JpaRepository<Rating, String> {
    // custom fiinder methods
    List<Rating>findByUserId(String userId);
    List<Rating>findByHotelId(String hotelId);
}