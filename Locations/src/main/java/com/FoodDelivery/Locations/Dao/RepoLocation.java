package com.FoodDelivery.Locations.Dao;

import com.FoodDelivery.Locations.Model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepoLocation extends JpaRepository<Location,Integer> {

    @Query(value = "SELECT l.rid FROM location l WHERE l.lid = :id",nativeQuery = true)
    public List<String> findRidByLid(int id);
}
