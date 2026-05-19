package com.example.backend_assess_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend_assess_2.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {

}