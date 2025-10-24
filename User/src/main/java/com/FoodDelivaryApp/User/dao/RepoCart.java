package com.FoodDelivaryApp.User.dao;

import com.FoodDelivaryApp.User.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoCart extends JpaRepository<Cart, Integer> {

    Cart findCartByUserId(int userId);
}
