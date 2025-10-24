package com.FoodDelivaryApp.User.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class CartItems {
    @Id
    private int Id;
    private int foodItemId;
    private int quantity;

    @ManyToOne
    @JoinColumn(name ="cart_id")
    private Cart cart;

}
