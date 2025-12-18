package com.example.libraryapp.controller;

import com.example.libraryapp.model.Telecast;
import com.example.libraryapp.service.TelecastService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/telecast")
public class TelecastController
{
    @Autowired
    private TelecastService telecastService;

    @GetMapping
    public List<Telecast> getAllTelecasts()
    {
        return telecastService.getAllTelecasts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Telecast> getTelecastById(@PathVariable Long id)
    {
        return telecastService.getTelecastById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Telecast createTelecast(@RequestBody Telecast Telecast)
    {
        return telecastService.saveTelecast(Telecast);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Telecast> updateTelecast(@PathVariable Long id, @RequestBody Telecast telecastDetails)
    {
        return telecastService.getTelecastById(id)
                .map(Telecast ->
                {
                    Telecast.setTitle(telecastDetails.getTitle());
                    Telecast.setPubYear(telecastDetails.getPubYear());
                    return ResponseEntity.ok(telecastService.saveTelecast(Telecast));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTelecast(@PathVariable Long id)
    {
        telecastService.deleteTelecast(id);
        return ResponseEntity.noContent().build();
    }
}
