package com.api.example.demo.service;

import com.api.example.demo.dto.PetInfoResponse;
import com.api.example.demo.dto.PetRequest;
import com.api.example.demo.dto.PetResponse;

public interface PetService {
    PetInfoResponse infoPet(Integer petId);

    PetResponse petRegister(PetRequest petRequest);
}
