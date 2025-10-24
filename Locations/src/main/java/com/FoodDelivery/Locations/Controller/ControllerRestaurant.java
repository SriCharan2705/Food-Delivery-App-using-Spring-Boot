package com.FoodDelivery.Locations.Controller;

import com.FoodDelivery.Locations.Model.Restaurant;
import com.FoodDelivery.Locations.Service.ServiceRestaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
public class ControllerRestaurant {

        @Autowired
        private ServiceRestaurant serviceRes;

        @GetMapping("/getAll")
        public ResponseEntity<List<Restaurant>> getAllRestaurants(){
            return serviceRes.getAllRestaurants();
        }
        @GetMapping("/rById")
        public ResponseEntity<Restaurant> getRestaurantById(@RequestParam int id){
            return serviceRes.getRestaurantById(id);
        }
        @GetMapping("/rByName")
        public ResponseEntity<Restaurant> getRestaurantByName(@RequestParam String name){
            return serviceRes.getRestaurantByName(name);
        }
        @GetMapping("/rBylId")
        public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(@RequestParam int locationId){
            return serviceRes.getRestaurantsByLocation(locationId);
        }
        @GetMapping("/rBylName")
        public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(@RequestParam String locationName){
            return serviceRes.getRestaurantsByLocation(locationName);
        }
        @GetMapping("/rByPincode")
        public ResponseEntity<List<Restaurant>> getRestaurantsByPincode(@RequestParam int pincode){
        return serviceRes.getRestaurantsByPincode(pincode);
        }

        @PostMapping("/addR")
        public ResponseEntity<Restaurant> addRestaurant(@RequestBody Restaurant restaurant){
            return serviceRes.addRestaurant(restaurant);
        }
}
