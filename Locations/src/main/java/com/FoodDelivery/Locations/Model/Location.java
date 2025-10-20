package com.FoodDelivery.Locations.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Location {

    @Id
    private int lId;
    private String lName;
    private int rId;
    private int pinCode;
    private List<String> activeDP;
}
