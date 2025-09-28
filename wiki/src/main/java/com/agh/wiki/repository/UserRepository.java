package com.agh.wiki.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agh.wiki.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
	  Optional<User> findByUserName(String userName);
	    Optional<User> findByEmail(String email);
}