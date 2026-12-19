package com.example.portofolio.model;

import java.util.List;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String foto;
    private String deskripsiSingkat;
    private List<String> pendidikan;
    private String email;
    private String github;

    public Profile() {
    }

    public Profile(String nama, String nim, String programStudi, String foto,
                String deskripsiSingkat, List<String> pendidikan,
                String email, String github) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.foto = foto;
        this.deskripsiSingkat = deskripsiSingkat;
        this.pendidikan = pendidikan;
        this.email = email;
        this.github = github;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getDeskripsiSingkat() {
        return deskripsiSingkat;
    }

    public void setDeskripsiSingkat(String deskripsiSingkat) {
        this.deskripsiSingkat = deskripsiSingkat;
    }

    public List<String> getPendidikan() {
        return pendidikan;
    }

    public void setPendidikan(List<String> pendidikan) {
        this.pendidikan = pendidikan;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }
}