package com.example.demo.service.impl;

import com.example.demo.client.PetClient;
import com.example.demo.mappers.PetMapper;
import com.example.demo.model.dto.*;
import com.example.demo.utils.UtilsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;

@ExtendWith(MockitoExtension.class)
class PetServiceImplTest {

    @InjectMocks
    PetServiceImpl service;

    @Mock
    PetClient client;

    @Mock
    PetMapper petMapper;

    PetDTO petFound;

    PetGetOut getOut;

    PetPostOutput postOut;

    PetPostInput petInput;

    Long id = 123456L;

    @BeforeEach
    public void init() {
        petFound = UtilsTest.petUtil(id);
        getOut = UtilsTest.petOutUtil();
        postOut = UtilsTest.petPostOut();
        petInput = UtilsTest.petPostInput();
    }

    @Test
    @DisplayName("Test of information return when querying for an id.")
    void getInfoPetTest(){
        Mockito.when(client.getPetById(anyLong())).thenReturn(petFound);
        Mockito.when(petMapper.toPetGetOut(any())).thenReturn(getOut);
        PetGetOut test = service.getInfoPet(id);
        assertNotNull(test);
    }

    @Test
    @DisplayName("Verification of the call to the client to retrieve by ID.")
    void callClientGetPetTest(){
        Mockito.when(client.getPetById(anyLong())).thenReturn(petFound);
        Mockito.when(petMapper.toPetGetOut(any())).thenReturn(getOut);
        service.getInfoPet(id);
        Mockito.verify(client).getPetById(any());
    }

    @Test
    @DisplayName("Customer service feedback.")
    void createPetTest(){
        Mockito.when(petMapper.toFullPetDto(any())).thenReturn(petFound);
        Mockito.when(petMapper.toPetPostResponse(any())).thenReturn(postOut);
        Mockito.when(client.createPet(any())).thenReturn(petFound);

        PetPostOutput out = service.createPet(petInput);

        assertNotNull(out);
    }

    @Test
    @DisplayName("Customer call verification test.")
    void callClientPostMethod(){
        Mockito.when(petMapper.toFullPetDto(any())).thenReturn(petFound);
        Mockito.when(petMapper.toPetPostResponse(any())).thenReturn(postOut);
        Mockito.when(client.createPet(any())).thenReturn(petFound);
        service.createPet(petInput);
        Mockito.verify(client).createPet(any());
    }

    @Test
    @DisplayName("Test cuando encuentra la mascota y ya no tiene que llamar al metodo de crear mascota")
    void createPetAndFoudPet(){
        PetPostInput pet = new PetPostInput(String.valueOf(petFound.id()), PetStatus.AVAILABLE,"Ejemplo","www.algo.com");
        Mockito.when(client.getPetById(anyLong())).thenReturn(petFound);
        Mockito.when(petMapper.toPetPostResponse(any())).thenReturn(postOut);
        PetPostOutput output = service.createPet(pet);
        assertNotNull(output);
    }
}