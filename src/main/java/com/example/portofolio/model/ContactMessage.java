package com.example.portofolio.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "contact_messages")
public class ContactMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama wajib diisi")
    @Column(nullable = false)
    private String nama;

    @NotBlank(message = "Email wajib diisi")
    @Email(message = "Format email tidak valid")
    @Column(nullable = false)
    private String email;

    @NotBlank(message = "Pesan wajib diisi")
    @Column(nullable = false, length = 2000)
    private String pesan;

    private LocalDateTime waktuKirim;

    public ContactMessage() {
    }

    public ContactMessage(Long id, String nama, String email, String pesan, LocalDateTime waktuKirim) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.pesan = pesan;
        this.waktuKirim = waktuKirim;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public LocalDateTime getWaktuKirim() {
        return waktuKirim;
    }

    public void setWaktuKirim(LocalDateTime waktuKirim) {
        this.waktuKirim = waktuKirim;
    }
}