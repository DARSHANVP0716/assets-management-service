package com.microservices.assets_management_service.controller.service;

import com.microservices.assets_management_service.controller.entities.Investors;
import com.microservices.assets_management_service.exceptions.CustomException;
import com.microservices.assets_management_service.repository.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvestorService {
    @Autowired
    private InvestorRepository investorRepository;

    public Investors createInvestor(Investors investors){
        if (investorRepository.findById(investors.getId()).isPresent()){
            throw new CustomException("Investor with Id "+investors.getId()+" is already exists");
        }
        Investors createdUsers = investorRepository.save(investors);
        return createdUsers;
    }


    public Investors getInvestorById(int investorId){
        Investors investor = investorRepository.findById(investorId).orElse(null);
//        if (investor==null){
//            throw new CustomException("Investor with Id "+investorId+" is not Found...!");
//        }
        return investor;
    }
}
