package com.FoodDelivery.Locations.Service;

import com.FoodDelivery.Locations.Dao.RepoLocation;
import com.FoodDelivery.Locations.Model.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceLocation {

    @Autowired
   private RepoLocation rl;

    public ResponseEntity<List<Location>> getAllLocations() {
        return new ResponseEntity<>(rl.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<Location> getLocationById(int id) {
        return new ResponseEntity<>(rl.findById(id).get(),HttpStatus.OK);
    }

    public ResponseEntity<Location> addLocation(Location location) {
        return new ResponseEntity<>(rl.save(location),HttpStatus.OK);
    }

    public ResponseEntity<Location> getLocationByPincode(int pincode) {
        return new ResponseEntity<>(rl.findLocationByPincode(pincode),HttpStatus.OK);
    }
}
