package com.project.smart_compliant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.smart_compliant.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	         Optional <User>findByEmail(String email);

}
