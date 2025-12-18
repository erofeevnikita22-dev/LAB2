package com.example.libraryapp.service;

import com.example.libraryapp.model.Telecast;
import com.example.libraryapp.repository.TelecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TelecastService
{
    @Autowired
    private TelecastRepository telecastRepository;

    public List<Telecast> getAllTelecasts()
    {
        return telecastRepository.findAll();
    }

    public Optional<Telecast> getTelecastById(Long id)
    {
        return telecastRepository.findById(id);
    }

    public Telecast saveTelecast(Telecast telecast)
    {
        return telecastRepository.save(telecast);
    }

    public void deleteTelecast(Long id)
    {
        telecastRepository.deleteById(id);
    }
}
