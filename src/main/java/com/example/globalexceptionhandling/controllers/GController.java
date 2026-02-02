package com.example.globalexceptionhandling.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.globalexceptionhandling.dao.UserDAO;
import com.example.globalexceptionhandling.entity.UserEntity;

@RestController
@RequestMapping("g1")
public class GController {
	@Autowired
	 UserDAO dao;
	@PostMapping("/user")
	public String f1(@Validated @RequestBody UserEntity ob)throws Exception {
		dao.save(ob);
		return "Your data is Added";
	}
}
