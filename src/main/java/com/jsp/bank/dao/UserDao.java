package com.jsp.bank.dao;

import org.springframework.stereotype.Repository;

import com.jsp.bank.repositary.UserRepositary;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class UserDao {

	private final UserRepositary userRepositary;
}
