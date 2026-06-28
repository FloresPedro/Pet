package com.example.demo.service;

import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;

public interface PetService {

    PetGetOut getInfoPet(Long id);

    PetPostOutput createPet(PetPostInput pet);

}