package com.example.demo.model.dto;

import java.time.LocalDateTime;

public record PetPostOutput (String transactionId,
                             LocalDateTime dateCreated,
                             PetStatus status,
                             String name){

}
