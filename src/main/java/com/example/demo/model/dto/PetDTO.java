package com.example.demo.model.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PetDTO {

    private Long id;

    private CategoryDTO category;

    private String name;

    private List<String> photoUrls;

    private List<TagDTO> tags;

    private PetStatus status;

}