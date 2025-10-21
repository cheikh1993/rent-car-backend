package com.example.rentcar.cartographie.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;



@Data
public class Properties {


    private int id;
    private int productivite;
    private double temperature;
    private int pecheurs;
}
