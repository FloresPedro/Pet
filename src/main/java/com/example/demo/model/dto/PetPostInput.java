package com.example.demo.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PetPostInput {

    private String id;

    private PetStatus status;

    private String name;

    private String photoUrls;

}
