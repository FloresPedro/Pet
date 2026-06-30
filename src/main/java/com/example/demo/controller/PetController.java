package com.example.demo.controller;

import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;
import com.example.demo.service.PetService;
import com.example.demo.utils.PetValidate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

@RestController
@RequestMapping("${app.api.pets.path}")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService){
        this.petService = petService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetGetOut> getInfoPet(@PathVariable Long id){
        PetValidate.validateId(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body( petService.getInfoPet(id));
    }

    @PostMapping
    public ResponseEntity<PetPostOutput> createPet(@RequestBody PetPostInput pet){
        PetValidate.validatePost(pet);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(petService.createPet(pet));
    }

}
