package com.example.demo.model.dto;

public record PetPostInput(String id,
                           PetStatus status,
                           String name,
                           String photoUrls) {

}
