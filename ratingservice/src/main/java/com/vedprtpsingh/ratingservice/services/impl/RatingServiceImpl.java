package com.vedprtpsingh.ratingservice.services.impl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vedprtpsingh.ratingservice.entities.Rating;
import com.vedprtpsingh.ratingservice.repositort.RatingRepository;
import com.vedprtpsingh.ratingservice.services.RatingService;
@Service
public class RatingServiceImpl implements RatingService {
    @Autowired
    private RatingRepository repository;

    @Override
    public Rating create(Rating rating) {
        return repository.save(rating);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return repository.findByHotelId(hotelId);
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatings() {
        return repository.findAll();
    }

}
