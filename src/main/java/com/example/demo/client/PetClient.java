package com.example.demo.client;

import com.example.demo.model.dto.PetDTO;

public interface PetClient {

    PetDTO getPetById(Long id);

    PetDTO createPet(PetDTO pet);
}
