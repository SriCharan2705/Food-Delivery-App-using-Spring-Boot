package com.FoodDelivaryApp.User.service;

import com.FoodDelivaryApp.User.dao.RepoCart;
import com.FoodDelivaryApp.User.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ServiceCart {

    @Autowired
    private RepoCart repoCart;

    public ResponseEntity<Cart> findByUserId(int userId) {
        return new ResponseEntity<>(repoCart.findCartByUserId(userId), HttpStatus.OK);
    }
}
