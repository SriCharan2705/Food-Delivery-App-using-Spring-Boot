package com.FoodDelivaryApp.User.service;

import com.FoodDelivaryApp.User.dao.RepoUser;
import com.FoodDelivaryApp.User.feign.UserInterface;
import com.FoodDelivaryApp.User.model.Restaurant;
import com.FoodDelivaryApp.User.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceUser {

    @Autowired
    private RepoUser repoUser;
    @Autowired
    private UserInterface userInterface;

    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(repoUser.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<Optional<User>> getUserById(int id){
        return new ResponseEntity<>(repoUser.findById(id),HttpStatus.OK);
    }

    public void addUser(User user) {
        repoUser.save(user);
    }


    public ResponseEntity<Restaurant> getAllRestaurants(String locationName) {
        return userInterface.getRestaurantByName(locationName);
    }

    public ResponseEntity<List<Restaurant>> getRestaurantByPinCode(int pincode) {
        return userInterface.getRestaurantsByPincode(pincode);
    }
}
