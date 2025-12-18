package com.example.libraryapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "telecasts")
@Data
public class Telecast
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(name = "publication_year")
    private int publicationYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "master_id")
    private Master master;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getPubYear() { return publicationYear; }
    public void setPubYear(Integer pubYear) { this.publicationYear = publicationYear; }
    public Master getMaster() { return master; }
    public void setMaster(Master author) { this.master = master; }
}
