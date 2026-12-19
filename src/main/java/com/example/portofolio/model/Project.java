package com.example.portofolio.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Judul proyek wajib diisi")
    @Column(nullable = false)
    private String judul;

    @NotBlank(message = "Deskripsi proyek wajib diisi")
    @Column(nullable = false, length = 1000)
    private String deskripsi;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "project_technologies", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "technology")
    private List<String> teknologi = new ArrayList<>();

    public Project() {
    }

    public Project(Long id, String judul, String deskripsi, List<String> teknologi) {
        this.id = id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.teknologi = teknologi != null ? teknologi : new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public List<String> getTeknologi() {
        return teknologi;
    }

    public void setTeknologi(List<String> teknologi) {
        this.teknologi = teknologi != null ? teknologi : new ArrayList<>();
    }
}