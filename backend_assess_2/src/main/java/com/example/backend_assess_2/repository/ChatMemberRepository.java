package com.example.backend_assess_2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend_assess_2.entity.ChatMember;

public interface ChatMemberRepository extends JpaRepository<ChatMember, Long> {

}