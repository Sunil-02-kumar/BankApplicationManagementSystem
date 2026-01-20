package com.tcs.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tcs.Enums.AccountStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class BankAccount
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long accountId;
	private String accountNumber;
	private String ifscCode;
	private double balance;
	private AccountStatus status;
	@OneToOne
	@JsonIgnore
	@JoinColumn(name="user_id")
	private User user;
	@OneToMany(mappedBy = "account")
	@JsonIgnore
	private List<Transaction> Transactions;
	
	public List<Transaction> getTransactions() {
		return Transactions;
	}
	public void setTransactions(List<Transaction> Transactions) {
		this.Transactions = Transactions;
	}

	public BankAccount() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getAccountId() {
		return accountId;
	}
	public void setAccountId(long accountId) {
		this.accountId = accountId;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public AccountStatus getStatus() {
		return status;
	}
	public void setStatus(AccountStatus status) {
		this.status = status;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
}
