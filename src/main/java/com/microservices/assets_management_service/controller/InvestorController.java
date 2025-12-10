package com.microservices.assets_management_service.controller;

import com.microservices.assets_management_service.controller.entities.Investors;
import com.microservices.assets_management_service.controller.service.InvestorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class InvestorController {
    @Autowired
    private InvestorService investorService;


    @PostMapping("/api/v1/investors")
    public ResponseEntity<Investors> createInvestor(@RequestBody Investors investors){
        Investors createdUser = investorService.createInvestor(investors);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/api/v1/investors/{investorId}")
    public ResponseEntity<Investors> getInvestorById(@PathVariable int investorId){
        Investors returnedUserById = investorService.getInvestorById(investorId);
        if (returnedUserById==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(returnedUserById, HttpStatus.OK);
    }
}
