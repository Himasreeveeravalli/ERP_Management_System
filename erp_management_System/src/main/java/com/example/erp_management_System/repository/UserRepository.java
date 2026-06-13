package com.example.erp_management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.erp_management_System.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}