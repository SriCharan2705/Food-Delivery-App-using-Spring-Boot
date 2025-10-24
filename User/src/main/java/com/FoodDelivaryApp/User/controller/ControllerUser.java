package com.FoodDelivaryApp.User.controller;

import com.FoodDelivaryApp.User.feign.UserInterface;
import com.FoodDelivaryApp.User.model.FoodItem;
import com.FoodDelivaryApp.User.model.Restaurant;
import com.FoodDelivaryApp.User.model.User;
import com.FoodDelivaryApp.User.service.ServiceUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class ControllerUser {

    @Autowired
    private ServiceUser serviceUser;

    @Autowired
    private UserInterface userInterface;

    @GetMapping("/findAll")
    public ResponseEntity<List<User>> getAllUsers(){
        return serviceUser.getAllUsers();
    }

    @GetMapping("/getUserById")
    public ResponseEntity<User> getUserById(@RequestParam int id){
        return getUserById(id);
    }

    @PostMapping("/addUser")
    public void addUser(@RequestBody User user){
         serviceUser.addUser(user);
    }



    //**************** Restaurants **************

    @GetMapping("/getRes")
    public ResponseEntity<Restaurant> getAllRestaurants(@RequestParam String locationName){
        return serviceUser.getAllRestaurants(locationName);
    }
    @GetMapping("/getResByPin")
    public ResponseEntity<List<Restaurant>> getAllRestaurantsByPinCode(@RequestParam int pincode){
        return serviceUser.getRestaurantByPinCode(pincode);
    }


    //********************* FoodItems *************************

    @GetMapping("/getFoodItems")
    public ResponseEntity<List<FoodItem>> getFoodItems(@RequestParam String rName){
        return  userInterface.getFoodItemsByRname(rName);
    }


}
