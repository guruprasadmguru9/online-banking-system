package com.jsp.bank.dao;

import org.springframework.stereotype.Repository;

import com.jsp.bank.repositary.AccountRepositary;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class AccountDao {

	private final AccountRepositary accountRepositary;
}
