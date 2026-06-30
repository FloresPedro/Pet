package com.example.demo.utils;

import com.example.demo.model.dto.PetDTO;
import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;

public class UtilsTest {

    public static PetDTO petUtil(Long id){
        return new PetDTO(id,null,"Chilindrina",null,null,null);
    }

    public static PetGetOut petOutUtil(){
        return new PetGetOut("1","Chil",null);
    }

    public static PetPostOutput petPostOut(){
        return new PetPostOutput("",null,null,"");
    }

    public static PetPostInput petPostInput(){
        return new PetPostInput("123",null,"ejemplo","");
    }
}
