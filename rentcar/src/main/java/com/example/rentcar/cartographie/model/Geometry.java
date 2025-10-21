package com.example.rentcar.cartographie.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class Geometry {


    private int id;
    private String type = "Point";
    private double[] coordinates;
}
