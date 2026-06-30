package com.example.demo.service.impl;

import com.example.demo.client.PetClient;
import com.example.demo.mappers.PetMapper;
import com.example.demo.model.dto.PetDTO;
import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;
import com.example.demo.service.PetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class PetServiceImpl implements PetService {

    private static final Logger log = LoggerFactory.getLogger(PetServiceImpl.class);

    private final PetClient client;

    private final PetMapper petMapper;

    public PetServiceImpl(PetClient client, PetMapper petMapper){
        this.client = client;
        this.petMapper = petMapper;
    }

    @Override
    public PetGetOut getInfoPet(Long id) {
        log.info("Id to search: {}", id);
        PetDTO petFound = client.getPetById(id);
        log.info("Pet found: {}", petFound);
        return petMapper.toPetGetOut(petFound);
    }

    @Override
    public PetPostOutput createPet(PetPostInput pet) {
        try {
            PetDTO petFound = client.getPetById(Long.valueOf(pet.id()));
            if (petFound != null && Objects.equals(petFound.id(), Long.valueOf(pet.id()))){
                return petMapper.toPetPostResponse(petFound);
            }
        } catch (Exception ex){
            log.info("El elemento no se a creado con anteriodidad: {}",ex.getMessage());
        }

        PetDTO newPet = petMapper.toFullPetDto(pet);
        log.info("Pet to create: {}", pet);
        PetDTO petCreate = client.createPet(newPet);
        log.info("Pet created: {}", petCreate);
        return petMapper.toPetPostResponse(petCreate);
    }
}
