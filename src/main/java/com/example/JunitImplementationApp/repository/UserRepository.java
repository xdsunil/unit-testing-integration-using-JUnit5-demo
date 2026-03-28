package com.example.JunitImplementationApp.repository;

import com.example.JunitImplementationApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
