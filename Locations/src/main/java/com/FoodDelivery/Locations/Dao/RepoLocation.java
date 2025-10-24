package com.FoodDelivery.Locations.Dao;

import com.FoodDelivery.Locations.Model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepoLocation extends JpaRepository<Location,Integer> {

    @Query(value = "SELECT * FROM location l WHERE l.pin_code=:pincode",nativeQuery = true)
    Location findLocationByPincode(int pincode);
}
