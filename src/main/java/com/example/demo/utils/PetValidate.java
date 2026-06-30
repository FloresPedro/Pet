package com.example.demo.utils;

import com.example.demo.constants.Constants;
import com.example.demo.model.dto.PetPostInput;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class PetValidate {

    public static void validatePost(PetPostInput petValidate){
        if (petValidate.name() == null || petValidate.name().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.METHOD_NOT_ALLOWED,
                    Constants.INVALID_INPUT
            );
        }

        if (petValidate.photoUrls() == null || petValidate.photoUrls().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.METHOD_NOT_ALLOWED,
                    Constants.INVALID_ID
            );
        }
    }

    public static void validateId(Long id){
        if (id <= Constants.ZERO) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    Constants.INVALID_ID
            );
        }
    }
}
