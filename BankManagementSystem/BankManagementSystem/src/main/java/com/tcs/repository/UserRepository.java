package com.tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	public User findByEmail(String string);

}
