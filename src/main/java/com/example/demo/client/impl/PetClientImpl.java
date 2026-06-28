package com.example.demo.client.impl;

import com.example.demo.client.PetClient;
import com.example.demo.model.dto.PetDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PetClientImpl implements PetClient {

    @Value("${api.endpoint.get-petId}")
    private String getPetEndpoint;

    @Value("${api.endpoint.post-pet}")
    private String postPetEndpoint;

    private final RestTemplate restTemplate;

    private PetClientImpl(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @Override
    public PetDTO getPetById(Long id) {
        return restTemplate
                .getForObject(getPetEndpoint, PetDTO.class, id);
    }

    @Override
    public PetDTO createPet(PetDTO pet) {
        return restTemplate
                .postForObject(postPetEndpoint, pet, PetDTO.class);
    }
}
