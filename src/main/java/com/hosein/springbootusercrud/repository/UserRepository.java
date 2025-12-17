package com.hosein.springbootusercrud.repository;

import com.hosein.springbootusercrud.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
