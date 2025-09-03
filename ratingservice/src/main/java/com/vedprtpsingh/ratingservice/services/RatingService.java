package com.vedprtpsingh.ratingservice.services;

import java.util.List;

import com.vedprtpsingh.ratingservice.entities.Rating;

public interface RatingService {
    //crate
    Rating create(Rating rating);

    //all rating
    List<Rating>getRatings();
    //get all by UserId
    List<Rating> getRatingByUserId(String userId);
    
    //get all by hotel
    List<Rating> getRatingByHotelId(String hotelId);

}
