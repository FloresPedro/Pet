package com.example.demo.model.dto;

import java.util.List;

public record PetDTO(Long id,
                     CategoryDTO category,
                     String name,
                     List<String> photoUrls,
                     List<TagDTO> tags,
                     PetStatus status) {
}