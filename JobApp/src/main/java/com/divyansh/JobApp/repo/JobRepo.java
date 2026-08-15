package com.divyansh.JobApp.repo;

import com.divyansh.JobApp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    @Query("SELECT DISTINCT j FROM JobPost j LEFT JOIN j.postTechStack t WHERE " +
           "LOWER(j.postProfile) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(j.postDesc) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(t) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<JobPost> searchByKeyword(@Param("keyword") String keyword);
}
