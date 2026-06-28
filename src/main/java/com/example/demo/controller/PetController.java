package com.example.demo.controller;

import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;
import com.example.demo.service.PetService;
import com.example.demo.utils.PetValidate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${app.api.pets.path}")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService){
        this.petService = petService;
    }

    @GetMapping("/{id}")
    public PetGetOut getInfoPet(@PathVariable Long id){
        PetValidate.validateId(id);
        return petService.getInfoPet(id);
    }

    @PostMapping
    public PetPostOutput createPet(@RequestBody PetPostInput pet){
        PetValidate.validatePost(pet);
        return petService.createPet(pet);
    }

}
