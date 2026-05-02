package com.testproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.testproject.User.User;

public interface UserRepository extends JpaRepository<User, Long> {
}