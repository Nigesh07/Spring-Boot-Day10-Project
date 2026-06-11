package com.example.day9lombok.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.day9lombok.domain.Bug;

public interface  BugRepository extends JpaRepository<Bug,Long>{

    List<Bug> findByProjectId(Long projectId);
    
    List<Bug> findByPriority(String status);

    List<Bug> findByStatus(String status);
}
