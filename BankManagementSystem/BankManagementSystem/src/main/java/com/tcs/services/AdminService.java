package com.tcs.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tcs.Entity.User;
@Service
public interface AdminService 
{
	public List<User> getAllUsers();
	public User finduserById(Long id);
	public User updateStatusById(Long id);
	
}
