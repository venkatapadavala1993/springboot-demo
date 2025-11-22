package com.example.demoMaven.repository;

import com.example.demoMaven.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
