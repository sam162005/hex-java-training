package com.repository;

import com.dto.CourseDto;
import com.dto.ReviewsDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReviewsRepository {
    public List<ReviewsDto> getReviewsBydId(int productId){
        List<ReviewsDto>list=new ArrayList<>();
        String sql = """
                Select p.id,p.name,r.id,r.rating,r.review_text from Product p JOIN Review r on p.id=r.product_id where p.id=? 
                """;
        try (Connection con = DBConnection.dbconnect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ReviewsDto dto = new ReviewsDto(
                        rs.getInt("id"),
                        rs.getInt("rating"),
                        rs.getString("review_text")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
