package com.FoodDelivaryApp.User.model;

import lombok.Data;
import java.util.List;

@Data
public class Restaurant {
        private int id;
        private String name;
        private String address;
        private Location location;
        private List<FoodItem> foodItems;

}
