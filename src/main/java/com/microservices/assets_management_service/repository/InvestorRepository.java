package com.microservices.assets_management_service.repository;

import com.microservices.assets_management_service.controller.entities.Investors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestorRepository extends JpaRepository<Investors, Integer> {
}
