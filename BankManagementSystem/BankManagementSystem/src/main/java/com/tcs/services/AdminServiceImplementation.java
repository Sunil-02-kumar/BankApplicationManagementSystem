package com.tcs.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.Entity.User;
import com.tcs.Enums.AccountStatus;
import com.tcs.repository.UserRepository;
@Service
public class AdminServiceImplementation implements AdminService
{
	@Autowired
	UserRepository userRepository;
	@Override
	public List<User> getAllUsers() 
	{
		return userRepository.findAll();
	}
	@Override
	public User finduserById(Long id) {
		return userRepository.findById(id).orElseThrow(()->new RuntimeException("no user found"));
	}
	@Override
	public User updateStatusById(Long id) 
	{
		User u=userRepository.findById(id).orElseThrow(()->new RuntimeException("no user found"));
		u.getBankAccount().setStatus(AccountStatus.APPROVED);
		userRepository.save(u);
		return u;
	}

	
}
