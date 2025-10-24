package com.FoodDelivaryApp.User.service;

import com.FoodDelivaryApp.User.dao.RepoCartItems;
import com.FoodDelivaryApp.User.model.CartItems;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCartItems {

    @Autowired
    private RepoCartItems repoCartItems;

    public ResponseEntity<List<CartItems>> getAllCartItems() {
        return new ResponseEntity<>(repoCartItems.findAll(), HttpStatus.OK);
    }

    public void addToCart(CartItems item) {
        repoCartItems.save(item);
    }
}
