package com.avinash.JobApp.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avinash.JobApp.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{  //(entity, primary key type)
	
	Optional<User> findByEmail(String email);

}