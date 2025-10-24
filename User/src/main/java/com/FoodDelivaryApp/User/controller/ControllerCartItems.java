package com.FoodDelivaryApp.User.controller;

import com.FoodDelivaryApp.User.model.CartItems;
import com.FoodDelivaryApp.User.service.ServiceCartItems;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ControllerCartItems {

    @Autowired
    private ServiceCartItems serCartItems;

    @GetMapping("/getAllItems")
    public ResponseEntity<List<CartItems>> getAllCartItem(){
        return serCartItems.getAllCartItems();
    }

    @PostMapping("/addItemToCart")
    public void addToCart(@RequestParam CartItems item){
        serCartItems.addToCart(item);
    }
}
