package com.dao;

import com.dto.ReviewsDto;

import java.util.List;

public interface ReviewsDao {
    public List<ReviewsDto>getReviewsById(int productId);
}
