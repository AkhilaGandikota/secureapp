package com.secure.secureapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.secure.secureapp.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
    Message findTopByOrderByIdDesc();
}