package com.FoodDelivaryApp.User.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
public class Location {
    private int Id;
    private String name;
    private int pinCode;
    private List<Restaurant> restaurant;
}
