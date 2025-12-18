package com.example.libraryapp.repository;

import com.example.libraryapp.model.Master;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MasterRepository extends JpaRepository<Master, Long>
{
}