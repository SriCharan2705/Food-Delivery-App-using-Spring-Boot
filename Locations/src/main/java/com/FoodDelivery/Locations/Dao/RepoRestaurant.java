package com.FoodDelivery.Locations.Dao;

import com.FoodDelivery.Locations.Model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RepoRestaurant extends JpaRepository<Restaurant,Integer> {

    @Query(value = "SELECT * FROM restaurant r WHERE r.location_id=:locationId",nativeQuery = true)
    List<Restaurant> findByLocationId(int locationId);
    @Query(value = "SELECT * FROM restaurant r WHERE r.location_id=(SELECT l.id FROM location l WHERE l.name =:locationName)",nativeQuery = true)
    List<Restaurant> findByLocationName(String locationName);

    @Query(value = "SELECT * FROM restaurant r WHERE r.location_id=(SELECT l.id FROM location l WHERE l.pin_code =:pincode)",nativeQuery = true)
    List<Restaurant> findByLocationPincode(int pincode);

    @Query(value = "SELECT * FROM restaurant r WHERE r.name =:name", nativeQuery = true)
    public Restaurant findByName(String name);
}

//// by Location FK
//Page<Restaurant> findByLocation_Id(Integer locationId, Pageable pageable);
//
//// by Location name (case-insensitive)
//Page<Restaurant> findByLocation_NameIgnoreCase(String locationName, Pageable pageable);
//
//// by Location pincode
//Page<Restaurant> findByLocation_PinCode(Integer pinCode, Pageable pageable);
//
//// by restaurant name
//Optional<Restaurant> findByNameIgnoreCase(String name);
//
//boolean existsByNameIgnoreCase(String name);
//}