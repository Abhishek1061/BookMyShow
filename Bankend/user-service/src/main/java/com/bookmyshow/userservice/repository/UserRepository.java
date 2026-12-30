package com.bookmyshow.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookmyshow.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
    
    
}
