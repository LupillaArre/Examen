package com.api.example.demo.controller;

import com.api.example.demo.dto.PetInfoResponse;
import com.api.example.demo.dto.PetRequest;
import com.api.example.demo.dto.PetResponse;
import com.api.example.demo.service.PetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PetController {

    private static final Logger log = LoggerFactory.getLogger(PetController.class);

    @Autowired
    private PetService petService;

    @GetMapping("/pet/{petid}")
    public PetInfoResponse getPetInfo(@PathVariable("petid") Integer petId) {
        log.info("################");
        log.info("ENTRA AL CONTROLLER pet/{}", petId);

        return petService.infoPet(petId);
    }

    @PostMapping("/pet")
    public PetResponse postPet(@RequestBody PetRequest petRequest) {
        log.info("################");
        log.info("ENTRA AL CONTROLLER pet para dar de alta");
        return petService.petRegister(petRequest);

    }

}
