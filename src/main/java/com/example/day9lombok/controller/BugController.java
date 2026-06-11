package com.example.day9lombok.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.day9lombok.domain.Bug;
import com.example.day9lombok.dto.BugResponseDTO;
import com.example.day9lombok.mapper.BugMapper;
import com.example.day9lombok.service.BugService;

import org.springframework.web.bind.annotation.GetMapping;





@RestController
@RequestMapping("/api")
public class BugController {


    @Autowired
    private BugService bugservice;   

    @GetMapping("/bugs")
    public ResponseEntity<List<BugResponseDTO>> getAllBugs() {
        List<Bug> bugs=bugservice.getAllBugs();
        List<BugResponseDTO> response=bugs.stream()
                        .map(BugMapper::toResponse)
                        .toList();
        return ResponseEntity.ok(response);
    }
    
}
