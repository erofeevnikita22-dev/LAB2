package com.example.libraryapp.repository;

import com.example.libraryapp.model.Telecast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelecastRepository  extends JpaRepository<Telecast, Long>
{
}