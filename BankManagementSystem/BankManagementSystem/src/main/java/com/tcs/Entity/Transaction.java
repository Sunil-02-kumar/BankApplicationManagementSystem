package com.tcs.Entity;

import java.time.LocalDate;

import com.tcs.Enums.TransactionType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Transaction 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long transactionId;
	private double amount;
	private TransactionType type;
	private LocalDate createdDate;
	public LocalDate getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}
	@ManyToOne
	@JoinColumn(name="account_id")
	private BankAccount account;
	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}
	public BankAccount getFromAccount() {
		return account;
	}
	public void setAccount(BankAccount Account) {
		this.account = Account;
	}
	
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public TransactionType getType() {
		return type;
	}
	public void setType(TransactionType type) {
		this.type = type;
	}
	
}
