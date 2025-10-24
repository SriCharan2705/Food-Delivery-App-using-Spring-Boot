package com.FoodDelivaryApp.User.dao;

import com.FoodDelivaryApp.User.model.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoCartItems extends JpaRepository<CartItems,Integer> {
}
