package com.avinash.JobApp.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avinash.JobApp.user.entity.UserRole;
import com.avinash.JobApp.user.entity.UserRoleId;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId>{
	
	List<UserRole> findByUser_Id(Long userId);
}