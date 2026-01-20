package com.tcs.services;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.Entity.BankAccount;
import com.tcs.Entity.User;
import com.tcs.Enums.AccountStatus;
import com.tcs.Enums.Role;
import com.tcs.repository.UserRepository;
@Service
public class RegisterServiceImpl implements RegistrationService
{
	@Autowired
	PasswordEncoder passwordEncoder;
	@Autowired
	UserRepository userRepository;
	@Override
	public User registerUser(User user) {

	    user.setRole(Role.USER);
	    user.setCreatedDate(LocalDate.now());
	    user.setPassword(passwordEncoder.encode(user.getPassword()));

	    BankAccount account = new BankAccount();
	    account.setAccountNumber(UUID.randomUUID().toString());
	    account.setIfscCode("BANK000123");
	    account.setBalance(0.0);
	    account.setStatus(AccountStatus.PENDING);

	    account.setUser(user);
	    user.setBankAccount(account);

	    return userRepository.save(user);
	}

}