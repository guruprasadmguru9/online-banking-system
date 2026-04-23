package com.jsp.bank.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.bank.entity.Account;



public interface AccountRepositary extends JpaRepository<Account, Integer> {

	Account findByAccountNumber(long accountNumber);
}
