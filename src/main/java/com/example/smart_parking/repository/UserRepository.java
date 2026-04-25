package com.example.smart_parking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_parking.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}