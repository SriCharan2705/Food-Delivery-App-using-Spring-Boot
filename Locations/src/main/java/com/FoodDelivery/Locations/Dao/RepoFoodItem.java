package com.FoodDelivery.Locations.Dao;

import com.FoodDelivery.Locations.Model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepoFoodItem extends JpaRepository<FoodItem,Integer> {

    @Query(value = "SELECT * FROM foodItem f WHERE f.restaurant_id =: rid", nativeQuery = true)
    List<FoodItem> findByRestaurantId(int rId);

    @Query(value = "SELECT * FROM food_item f WHERE f.restaurant_id = (SELECT r.id FROM restaurant r WHERE r.name=:rName)",nativeQuery = true)
    List<FoodItem> findByRestaurantName(String rName);
}
