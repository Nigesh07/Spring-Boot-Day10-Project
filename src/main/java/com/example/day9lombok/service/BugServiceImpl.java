package com.example.day9lombok.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.day9lombok.domain.Bug;
import com.example.day9lombok.repository.BugRepository;

@Service
public class BugServiceImpl implements  BugService{
    @Autowired
    private BugRepository bugrepository;

    @Override
    public List<Bug> getAllBugs() {
        return bugrepository.findAll();
    }

    @Override
    public List<Bug> findByProjectId(Long projectId) {
         return bugrepository.findByProjectId(projectId);
    }

    @Override
    public List<Bug> findByPriority(String status) {
         return bugrepository.findByPriority(status);
    }
    
    @Override
    public List<Bug> findByStatus(String status) {
        return bugrepository.findByStatus(status);
    }

    @Override
    public List<Bug> createbug() {
        return bugrepository.findAll();
    }

    @Override
    public Bug updatebug(Long id, Bug bug) {
        return bugrepository.save(bug);
    }

    @Override
    public Bug createBug(Bug bug) {
        return bugrepository.save(bug);
}

}
