package com.example.rentcar.cartographie.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Data
public class ZonePeche {

    private int id;
    private String type = "Feature";
    private Geometry geometry;
    private Properties properties;
}