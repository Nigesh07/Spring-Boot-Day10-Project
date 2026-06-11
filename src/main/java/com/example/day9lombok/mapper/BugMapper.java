package com.example.day9lombok.mapper;

import com.example.day9lombok.domain.Bug;
import com.example.day9lombok.dto.BugRequestDTO;
import com.example.day9lombok.dto.BugResponseDTO;

public class BugMapper {
    public static Bug toEntity(BugRequestDTO bugRequestDTO){
    Bug bug=new Bug();
    bug.setTitle(bugRequestDTO.getTitle());
    bug.setDescription(bugRequestDTO.getDescription());
    bug.setStatus(bugRequestDTO.getStatus());
    bug.setPriority(bugRequestDTO.getPriority());
    return bug;
    }

    public static BugResponseDTO toResponse(Bug bug){
        BugResponseDTO dto=new BugResponseDTO();
        dto.setTitle(bug.getTitle());
        dto.setDescription(bug.getDescription());
        dto.setStatus(bug.getStatus());
        dto.setPriority(bug.getPriority());
        return dto;
    }


}

