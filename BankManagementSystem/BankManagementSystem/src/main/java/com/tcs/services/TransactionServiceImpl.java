package com.tcs.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.config.TxNamespaceHandler;

import com.tcs.Entity.BankAccount;
import com.tcs.Entity.Transaction;
import com.tcs.Enums.TransactionType;
import com.tcs.repository.BankAccountRepository;
import com.tcs.repository.TransactionRepository;

@Service 
public class TransactionServiceImpl implements TransactionService
{
	@Autowired
	private BankAccountRepository bankAccountRepository;
	
	@Autowired
	private TransactionRepository transactionRepository;
	@Override
	public Transaction deposit(long userId, double amount) 
	{
		BankAccount account=bankAccountRepository.findByAccountId(userId);
		account.setBalance(account.getBalance()+amount);
		Transaction t=new Transaction();
		t.setAmount(amount);
		t.setAccount(account);
		t.setCreatedDate(LocalDate.now());
		t.setType(TransactionType.CREDIT);
		bankAccountRepository.save(account);
		return transactionRepository.save(t);
	}
	@Override
	public Transaction withdraw(long userId, double amount) {
		BankAccount account=bankAccountRepository.findByAccountId(userId);
		account.setBalance(account.getBalance()-amount);
		Transaction t=new Transaction();
		t.setAmount(amount);
		t.setAccount(account);
		t.setCreatedDate(LocalDate.now());
		t.setType(TransactionType.DEBIT);
		bankAccountRepository.save(account);
		return transactionRepository.save(t);
	}

	@Override
	public Transaction transfer(long fromUserId, long toUserid, double amount) 
	{
		BankAccount fromAccount=bankAccountRepository.findByAccountId(fromUserId);
		BankAccount toAccount=bankAccountRepository.findByAccountId(toUserid);
		fromAccount.setBalance(fromAccount.getBalance()-amount);
		toAccount.setBalance(toAccount.getBalance()+amount);
		Transaction t= new Transaction();
		t.setAmount(amount);
		t.setAccount(fromAccount);
		t.setCreatedDate(LocalDate.now());
		t.setType(TransactionType.TRANSFER);
		bankAccountRepository.save(fromAccount);
		bankAccountRepository.save(toAccount);
		return transactionRepository.save(t);
	}

	@Override
	public List<Transaction> getMyTransactions(long userId) {
		BankAccount account=bankAccountRepository.findByAccountId(userId);
		return transactionRepository.findByAccount(account);
	}
	
}