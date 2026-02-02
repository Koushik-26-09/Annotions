package com.example.globalexceptionhandling.dao;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.globalexceptionhandling.entity.UserEntity;


@Repository
public interface UserDAO extends JpaRepository<UserEntity, String>{
	 
}
