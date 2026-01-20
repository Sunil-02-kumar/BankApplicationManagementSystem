package com.tcs.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.tcs.Entity.User;
import com.tcs.Enums.Role;
import com.tcs.repository.UserRepository;

import jakarta.annotation.PostConstruct;
@Component
public class AdminServiceSetUp 
{
	@Autowired
	PasswordEncoder passwordEncoder;
	@Autowired
	UserRepository userRepository;
	@PostConstruct
	public void initAdmin()
	{
		if(userRepository.findByEmail("admin@bank.com")==null)
		{
			User admin=new User();
			admin.setFullName("Bank Admin");
			admin.setPassword(passwordEncoder.encode("bank@123"));
			admin.setEmail("admin@bank.com");
			admin.setPhoneNo("9876543210");
			admin.setRole(Role.ADMIN);
			userRepository.save(admin);
		}
	}
}
