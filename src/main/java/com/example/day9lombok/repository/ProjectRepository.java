package com.example.day9lombok.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.day9lombok.domain.Project;


public interface  ProjectRepository extends JpaRepository<Project,Long>{


}
