package com.example.libraryapp.controller;

import com.example.libraryapp.model.Master;
import com.example.libraryapp.service.MasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/masters")
public class MasterController
{
    @Autowired
    private MasterService masterService;

    @GetMapping
    public List<Master> getAllMasters()
    {
        return masterService.getAllMasters();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Master> getMasterById(@PathVariable Long id)
    {
        return masterService.getMasterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Master createMaster(@RequestBody Master Master)
    {
        return masterService.saveMaster(Master);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Master> updateMaster(@PathVariable Long id, @RequestBody Master masterDetails)
    {
        return masterService.getMasterById(id)
                .map(Master ->
                {
                    Master.setName(masterDetails.getName());
                    Master.setBirthDate(masterDetails.getBirthDate());
                    return ResponseEntity.ok(masterService.saveMaster(Master));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaster(@PathVariable Long id)
    {
        masterService.deleteMaster(id);
        return ResponseEntity.noContent().build();
    }
}
