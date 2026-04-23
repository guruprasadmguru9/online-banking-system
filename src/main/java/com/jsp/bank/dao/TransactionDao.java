package com.jsp.bank.dao;

import org.springframework.stereotype.Repository;

import com.jsp.bank.repositary.TransactionRepositary;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class TransactionDao {

	private final TransactionRepositary TransactionRepositary;
}
