package com.FoodDelivery.Locations.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter @Setter
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String name;
    private int pinCode;

    @JsonManagedReference
    @OneToMany(mappedBy = "location")
    private List<Restaurant> restaurant;
}
