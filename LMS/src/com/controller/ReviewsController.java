package com.controller;

import com.dao.ReviewsDao;
import com.dao.impl.ReviewsDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorLearnerDto;
import com.dto.ReviewsDto;

import java.util.List;
import java.util.Scanner;

public class ReviewsController {
    Scanner sc=new Scanner(System.in);
    ReviewsDao reviewsDao=new ReviewsDaoImpl();
    public void process() {
        while (true) {
            IO.println("Product Reviews");
            IO.println("1. View Product Reviews");
            IO.println("0. Exit");
            int input = sc.nextInt();
            if (input == 0) {
                break;
            }
            switch (input) {
                case 1 -> {
                    System.out.println("Enter Product ID:");
                    int productId = sc.nextInt();
                    List<ReviewsDto> list = reviewsDao.getReviewsById(productId);
                    if (list.isEmpty()) {
                        IO.println("No Reviews for this product");
                    } else {
                        list.forEach(System.out::println);
                        IO.println("------------------------");
                    }
                }
                default -> IO.println("Invalid input");
            }
        }
    }
}
