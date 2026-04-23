package com.jsp.bank.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.bank.entity.Account;
import com.jsp.bank.entity.Transaction;



public interface TransactionRepositary extends JpaRepository<Transaction, Integer> {

	Account ffindBySourceAccount_AccountNumAccount(long accountNumber);
}
