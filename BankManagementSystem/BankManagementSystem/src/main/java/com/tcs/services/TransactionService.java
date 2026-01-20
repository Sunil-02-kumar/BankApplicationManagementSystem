package com.tcs.services;

import java.util.List;

import com.tcs.Entity.Transaction;

public interface TransactionService 
{
	Transaction deposit(long userId,double amount);
	Transaction withdraw(long userId,double amount);
	Transaction transfer(long fromUserId,long toUserid,double amount);
	List<Transaction> getMyTransactions(long userId);
}
