package com.microservices.assets_management_service.controller.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Investors {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    Boolean kyc_status;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate created_at;

    public Investors(int id, String name, Boolean kyc_status, LocalDate created_at) {
        this.id = id;
        this.name = name;
        this.kyc_status = kyc_status;
        this.created_at = created_at;
    }

    public Investors(){
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getKyc_status() {
        return kyc_status;
    }

    public void setKyc_status(Boolean kyc_status) {
        this.kyc_status = kyc_status;
    }

    public LocalDate getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDate created_at) {
        this.created_at = created_at;
    }
}
