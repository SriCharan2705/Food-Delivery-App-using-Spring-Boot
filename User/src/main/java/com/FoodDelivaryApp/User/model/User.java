package com.FoodDelivaryApp.User.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    private int id;
    private String name;
    private String mobileNo;
    private String address;

    @OneToOne(mappedBy = "user")
    private Cart cart;


}
