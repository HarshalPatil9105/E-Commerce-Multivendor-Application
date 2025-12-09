package com.harshal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harshal.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

	
}
