package com.example.libraryapp.service;

import com.example.libraryapp.model.Master;
import com.example.libraryapp.repository.MasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MasterService
{
    @Autowired
    private MasterRepository masterRepository;

    public List<Master> getAllMasters()
    {
        return masterRepository.findAll();
    }

    public Optional<Master> getMasterById(Long id)
    {
        return masterRepository.findById(id);
    }

    public Master saveMaster(Master master)
    {
        return masterRepository.save(master);
    }

    public void deleteMaster(Long id)
    {
        masterRepository.deleteById(id);
    }
}
