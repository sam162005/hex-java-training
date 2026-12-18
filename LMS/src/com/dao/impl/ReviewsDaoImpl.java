package com.dao.impl;

import com.dao.ReviewsDao;
import com.dto.ReviewsDto;
import com.repository.ReviewsRepository;

import java.util.List;

public class ReviewsDaoImpl implements ReviewsDao {
    ReviewsRepository reviewsRepository=new ReviewsRepository();
    public List<ReviewsDto> getReviewsById(int productId) {
        return reviewsRepository.getReviewsBydId(productId);
    }
}
