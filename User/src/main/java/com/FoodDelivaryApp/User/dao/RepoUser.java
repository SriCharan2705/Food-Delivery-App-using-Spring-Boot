package com.FoodDelivaryApp.User.dao;

import com.FoodDelivaryApp.User.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepoUser extends JpaRepository<User,Integer> {

}
