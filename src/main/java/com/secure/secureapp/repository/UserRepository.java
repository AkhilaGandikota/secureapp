package com.secure.secureapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.secure.secureapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
