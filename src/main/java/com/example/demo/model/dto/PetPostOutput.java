package com.example.demo.model.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PetPostOutput {

    private String transactionId;

    private LocalDateTime dateCreated;

    private PetStatus status;

    private String name;

}
