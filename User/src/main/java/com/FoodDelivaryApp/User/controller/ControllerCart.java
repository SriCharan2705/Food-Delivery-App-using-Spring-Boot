package com.FoodDelivaryApp.User.controller;

import com.FoodDelivaryApp.User.model.Cart;
import com.FoodDelivaryApp.User.service.ServiceCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerCart {

    @Autowired
    private ServiceCart serCart;

    @GetMapping("/getCart")
    public ResponseEntity<Cart> getCartByUserId(@RequestParam int userId){
        return serCart.findByUserId(userId);
    }

}
