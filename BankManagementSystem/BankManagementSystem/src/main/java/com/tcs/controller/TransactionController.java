package com.tcs.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.Entity.Transaction;
import com.tcs.services.TransactionService;

@RestController
@RequestMapping("/user/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit/{userId}/{amount}")
    public Transaction deposit(
            @PathVariable Long userId,
            @PathVariable double amount) {

        return transactionService.deposit(userId, amount);
    }

    @PostMapping("/withdraw/{userId}/{amount}")
    public Transaction withdraw(
            @PathVariable Long userId,
            @PathVariable double amount) {

        return transactionService.withdraw(userId, amount);
    }

    @PostMapping("/transfer/{fromUserId}/{toUserId}/{amount}")
    public Transaction transfer(
            @PathVariable Long fromUserId,
            @PathVariable Long toUserId,
            @PathVariable double amount) {

        return transactionService.transfer(fromUserId, toUserId, amount);
    }

    @GetMapping("/history/{userId}")
    public List<Transaction> history(@PathVariable Long userId) {
        return transactionService.getMyTransactions(userId);
    }
}

