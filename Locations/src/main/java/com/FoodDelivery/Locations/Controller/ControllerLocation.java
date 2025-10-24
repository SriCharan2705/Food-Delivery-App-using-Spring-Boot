package com.FoodDelivery.Locations.Controller;

import com.FoodDelivery.Locations.Model.Location;
import com.FoodDelivery.Locations.Service.ServiceLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/location")
public class ControllerLocation {

    @Autowired
    private ServiceLocation sl;

    @GetMapping("/getAll")
    public ResponseEntity<List<Location>> getAllLocations(){
        return sl.getAllLocations();
    }
    @GetMapping("/getById")
    public ResponseEntity<Location> getLocationById(@RequestParam int id){
        return sl.getLocationById(id);
    }
    @GetMapping("/getByPincode")
    public ResponseEntity<Location> getLocationByPincode(@RequestParam int pincode){
        return sl.getLocationByPincode(pincode);
    }
    @PostMapping("/add")
    public ResponseEntity<Location> addLocation(@RequestBody Location location){
        return sl.addLocation(location);
    }
}
