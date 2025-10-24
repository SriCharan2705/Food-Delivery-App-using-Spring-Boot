package com.FoodDelivery.Locations.Controller;

import com.FoodDelivery.Locations.Model.FoodItem;
import com.FoodDelivery.Locations.Service.ServiceFoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foodItem")
public class ControllerFoodItem {

    @Autowired
    private ServiceFoodItem serviceFood;

    @GetMapping("/allFoodItems")
    public ResponseEntity<List<FoodItem>> getAllFoodItems(){
        return serviceFood.getAllFoodItems();
    }

    @GetMapping("/getFoodItemsByRid")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRid(@RequestParam int rId){
        return serviceFood.getFoodItemsByRid(rId);
    }

    @GetMapping("/getFoodItemsByRname")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRname(@RequestParam String rName){
        return serviceFood.getFoodItemsByRname(rName);
    }


    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItem> addFoodItem(@RequestBody FoodItem foodItem){
        return serviceFood.addFoodItem(foodItem);
    }

}
