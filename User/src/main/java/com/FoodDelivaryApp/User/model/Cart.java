package com.FoodDelivaryApp.User.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Cart {
    @Id
    private int id;

    @OneToOne
    @JoinColumn(name = "cart_id")
    private User user;

    @OneToMany(mappedBy = "cart")
    private List<CartItems> cartItems;
}
