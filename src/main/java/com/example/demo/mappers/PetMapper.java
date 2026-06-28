package com.example.demo.mappers;

import com.example.demo.model.dto.PetDTO;
import com.example.demo.model.dto.PetGetOut;
import com.example.demo.model.dto.PetPostInput;
import com.example.demo.model.dto.PetPostOutput;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", imports = {UUID.class, LocalDateTime.class})
public interface PetMapper {

    @Mapping(target = "photoUrls", source = "photoUrls", qualifiedByName = "stringToList")
    PetDTO toFullPetDto(PetPostInput petRequest);

    @Named("stringToList")
    default List<String> stringToList(String url){
        if(url == null || url.trim().isEmpty()){
            return Collections.emptyList();
        }

        return Collections.singletonList(url);
    }

    @Mapping(target = "transactionId", expression = "java(UUID.randomUUID().toString())")
    @Mapping(target = "dateCreated", expression = "java(LocalDateTime.now())")
    PetPostOutput toPetPostResponse(PetDTO pet);

    PetGetOut toPetGetOut(PetDTO pet);
}
