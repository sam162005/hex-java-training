package com.model;

public class Reviews {
    private int id;
    private int rating;
    private String reviewText;

    public Reviews(){

    }
    public Reviews(int id, int rating, String reviewText) {
        this.id = id;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }
}
