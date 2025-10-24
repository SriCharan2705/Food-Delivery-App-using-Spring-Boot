package com.FoodDelivery.Locations.Service;

import com.FoodDelivery.Locations.Dao.RepoFoodItem;
import com.FoodDelivery.Locations.Model.FoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.xml.transform.OutputKeys;
import java.util.List;

@Service
public class ServiceFoodItem {
    @Autowired
    private RepoFoodItem repoFood;

    public ResponseEntity<List<FoodItem>> getAllFoodItems() {
        return new ResponseEntity<>(repoFood.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<List<FoodItem>> getFoodItemsByRid(int rId) {
        return new ResponseEntity<>(repoFood.findByRestaurantId(rId),HttpStatus.OK);
    }

    public ResponseEntity<List<FoodItem>> getFoodItemsByRname(String rName) {
        return new ResponseEntity<>(repoFood.findByRestaurantName(rName),HttpStatus.OK);
    }

    public ResponseEntity<FoodItem> addFoodItem(FoodItem foodItem) {
        return new ResponseEntity<>(repoFood.save(foodItem),HttpStatus.CREATED);
    }
}
