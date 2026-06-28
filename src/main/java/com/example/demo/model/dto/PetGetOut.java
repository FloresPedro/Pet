package com.example.demo.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PetGetOut {

    private String id;

    private String name;

    private PetStatus status;

}
