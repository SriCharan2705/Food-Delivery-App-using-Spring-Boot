package com.FoodDelivaryApp.User.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
public class FoodItem {
    private int id;
    private String name;
    private boolean veg;
    private boolean available;
    private int price;
    private Restaurant restaurant;

}
