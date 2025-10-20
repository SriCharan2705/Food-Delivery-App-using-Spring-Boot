package com.FoodDelivery.Locations.Controller;

import com.FoodDelivery.Locations.Model.Location;
import com.FoodDelivery.Locations.Service.ServiceLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ControllerLocation {

    @Autowired
    private ServiceLocation sl;

    @GetMapping("/getAllL")
    public ResponseEntity<List<Location>> getAllLocations(){
        return sl.getAllLocations();
    }
    @GetMapping("/getLById")
    public ResponseEntity<Location> getLocationById(@RequestParam int id){
        return sl.getLocationById(id);
    }
    @GetMapping("/getRidsByLid")
    public ResponseEntity<List<String>> getRestaurantsByLocationId(@RequestParam int id){
        return sl.getRIdsByLid(id);
    }
    @PostMapping("/addLocation")
    public ResponseEntity<Location> addLocation(@RequestBody Location location){
        return sl.addLocation(location);
    }
}
