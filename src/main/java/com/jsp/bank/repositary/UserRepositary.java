package com.jsp.bank.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.bank.entity.User;


public interface UserRepositary extends JpaRepository<User, Integer>{

	User findByEmail(String email);
}
