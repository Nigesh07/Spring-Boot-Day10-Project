package com.example.day9lombok.service;

import com.example.day9lombok.domain.Bug;
import java.util.List;


public interface BugService {

       List<Bug> getAllBugs();
       List<Bug> findByProjectId(Long projectId);
       List<Bug> findByPriority(String status);
       List<Bug> findByStatus(String status);
       List<Bug> createbug();
       Bug updatebug(Long id, Bug bug);
       Bug createBug(Bug bug);

}
