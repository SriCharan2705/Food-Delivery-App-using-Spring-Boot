package com.FoodDelivaryApp.User.feign;


import com.FoodDelivaryApp.User.model.FoodItem;
import com.FoodDelivaryApp.User.model.Restaurant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("LOCATIONS")
public interface UserInterface {

    @GetMapping("/foodItem/allFoodItems")
    public ResponseEntity<List<FoodItem>> getAllFoodItems();

    @GetMapping("/foodItem/getFoodItemsByRid")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRid(@RequestParam int rId);

    @GetMapping("/foodItem/getFoodItemsByRname")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRname(@RequestParam String rName);



    @GetMapping("/restaurant/getAll")
    public ResponseEntity<List<Restaurant>> getAllRestaurants();

    @GetMapping("/restaurant/rById")
    public ResponseEntity<Restaurant> getRestaurantById(@RequestParam int id);

    @GetMapping("/restaurant/rByName")
    public ResponseEntity<Restaurant> getRestaurantByName(@RequestParam String rName);
    @GetMapping("/restaurant/rBylId")
    public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(@RequestParam int locationId);

    @GetMapping("/restaurant/rBylName")
    public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(@RequestParam String locationName);
    @GetMapping("/restaurant/rByPincode")
    public ResponseEntity<List<Restaurant>> getRestaurantsByPincode(@RequestParam int pincode);

}
