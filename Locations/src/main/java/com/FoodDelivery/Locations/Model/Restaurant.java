package com.FoodDelivery.Locations.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter @Setter
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @JsonManagedReference
    @OneToMany(mappedBy = "restaurant")
    private List<FoodItem> foodItems;

}
