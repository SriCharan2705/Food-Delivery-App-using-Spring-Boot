package com.FoodDelivery.Locations.Service;

import com.FoodDelivery.Locations.Dao.RepoRestaurant;
import com.FoodDelivery.Locations.Model.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class ServiceRestaurant {

    @Autowired
    private RepoRestaurant repoRes;

    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return new ResponseEntity<>(repoRes.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(int locationId) {
        return new ResponseEntity<>(repoRes.findByLocationId(locationId), HttpStatus.OK);
    }

    public ResponseEntity<List<Restaurant>> getRestaurantsByLocation(@RequestParam String locationName){
        return new ResponseEntity<>(repoRes.findByLocationName(locationName),HttpStatus.OK);
    }

    public ResponseEntity<List<Restaurant>> getRestaurantsByPincode(int pincode) {
        return new ResponseEntity<>(repoRes.findByLocationPincode(pincode),HttpStatus.OK);
    }

    public ResponseEntity<Restaurant> getRestaurantById(int id) {
        return new ResponseEntity<>(repoRes.findById(id).get(),HttpStatus.OK);
    }

    public ResponseEntity<Restaurant> getRestaurantByName(String name) {
        return new ResponseEntity<>(repoRes.findByName(name),HttpStatus.OK);
    }

    public ResponseEntity<Restaurant> addRestaurant(Restaurant restaurant) {
        repoRes.save(restaurant);
        return new ResponseEntity<>(repoRes.findById(restaurant.getId()).get(),HttpStatus.OK);
    }
}
