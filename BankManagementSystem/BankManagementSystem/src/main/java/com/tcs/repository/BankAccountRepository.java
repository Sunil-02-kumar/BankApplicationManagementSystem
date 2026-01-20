package com.tcs.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.Entity.BankAccount;



public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

    BankAccount findByAccountId(Long userId);
}

