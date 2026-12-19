package com.example.portofolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.portofolio.model.ContactMessage;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
}