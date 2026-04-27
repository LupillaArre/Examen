package com.api.example.demo.service.impl;

import com.api.example.demo.Util;
import com.api.example.demo.config.AppConfig;
import com.api.example.demo.controller.PetController;
import com.api.example.demo.dto.PetInfoResponse;
import com.api.example.demo.dto.PetRequest;
import com.api.example.demo.dto.PetResponse;
import com.api.example.demo.service.PetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PetServiceImpl implements PetService {

    private static final Logger log = LoggerFactory.getLogger(PetServiceImpl.class);

    @Autowired
    RestTemplate restTemplate;

    @Override
    public PetInfoResponse infoPet(Integer petId) {
        PetInfoResponse petInfoResponse = new PetInfoResponse();
        try{
            String url = Util.getPet + petId;

            ResponseEntity<PetInfoResponse> responseService = restTemplate.exchange(url, HttpMethod.GET, null, PetInfoResponse.class);
            log.info("Response {}", responseService.getBody());

            petInfoResponse=responseService.getBody();
            log.info("Fin del servicio pet/{}", petId);
            log.info("###########################");
            return petInfoResponse;

        }catch(Exception e){
            log.info("Ocurrio un error al consumir el servicio pet");
            return petInfoResponse;
        }
    }

    @Override
    public PetResponse petRegister(PetRequest petRequest) {

        PetResponse petResponse = new PetResponse();
        try{
            String url = Util.postPet;

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<PetRequest> entity = new HttpEntity<>(petRequest, headers);

            ResponseEntity<PetResponse> responseService = restTemplate.exchange(url, HttpMethod.POST, entity, PetResponse.class);
            log.info("Response {}", responseService.getBody());

            if(!responseService.getStatusCode().equals(HttpStatus.OK) && responseService.getBody()!=null){
                log.info("Ocurrio un error al consumir el servicio pet code {}", responseService.getBody().getCode());
                log.info("Fin del servicio pet");
                log.info("###########################");
               return responseService.getBody();
            }else{
                petResponse=responseService.getBody();
                log.info("Fin del servicio pet");
                log.info("###########################");
                return petResponse;
            }
        }catch (Exception e){
            log.info("Ocurrio un error al consumir el servicio pet ");
            return petResponse;
        }

    }
}
