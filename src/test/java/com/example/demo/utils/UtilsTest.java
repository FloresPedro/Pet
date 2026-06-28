package com.example.demo.utils;

import com.example.demo.model.dto.PetDTO;
import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;

public class UtilsTest {

    public static PetDTO petUtil(Long id){
        return PetDTO.builder().id(id).build();
    }

    public static PetGetOut petOutUtil(){
        return PetGetOut.builder().build();
    }

    public static PetPostOutput petPostOut(){
        return PetPostOutput.builder().build();
    }

    public static PetPostInput petPostInput(){
        return PetPostInput.builder().build();
    }
}
