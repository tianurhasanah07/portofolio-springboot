package com.example.portofolio.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Profile;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import com.example.portofolio.repository.ContactMessageRepository;
import com.example.portofolio.repository.ProjectRepository;

import jakarta.annotation.PostConstruct;

@Service
public class PortofolioService {

    private final ProjectRepository projectRepository;
    private final ContactMessageRepository contactMessageRepository;

    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();

    public PortofolioService(
            ProjectRepository projectRepository,
            ContactMessageRepository contactMessageRepository
    ) {
        this.projectRepository = projectRepository;
        this.contactMessageRepository = contactMessageRepository;

        // 1. Data Profil
        this.profile = new Profile(
                "Tiah Nur Hasanah",
                "202515057",
                "Teknologi Rekayasa Perangkat Lunak",
                "/images/profile.jpg",
                "Mahasiswa yang sedang membangun aplikasi web Spring Boot, RESTful API, dan antarmuka pengguna.",
                List.of(
                        "Politeknik Kelapa Sawit Citra Widya Edukasi (Semester 3)",
                        "SMA S Islam Darul Huda Lirik",
                        "SMP N 5 Ukui",
                        "SD N 015 Bukit Gajah"
                ),
                "tiahnur@mhs.cwe.ac.id",
                "https://github.com/tianurhasanah07"
        );

        // 2. Keahlian
        skills.add(new Skill(1L, "Java & Spring Boot", "Menengah"));
        skills.add(new Skill(2L, "RESTful API & JSON", "Menengah"));
        skills.add(new Skill(3L, "HTML, CSS & Thymeleaf", "Menengah"));
        skills.add(new Skill(4L, "UI/UX Design & Figma", "Menengah"));
        skills.add(new Skill(5L, "Git & GitHub", "Menengah"));
    }

    @PostConstruct
    public void initSeedData() {
        if (projectRepository.count() == 0) {
            projectRepository.save(new Project(
                    null,
                    "Sawit Lestari Edu",
                    "Aplikasi edukasi kelapa sawit berkelanjutan lengkap dengan perancangan antarmuka dan alur prototipe.",
                    List.of("Figma", "UI/UX", "Prototyping")
            ));
            projectRepository.save(new Project(
                    null,
                    "Portofolio Spring Boot & REST API",
                    "Website portofolio pribadi berbasis Spring Boot dan Thymeleaf yang dilengkapi endpoint RESTful API.",
                    List.of("Java", "Spring Boot", "Thymeleaf", "REST API")
            ));
            projectRepository.save(new Project(
                    null,
                    "SiRuang (Web Peminjaman Ruangan)",
                    "Pengembangan aplikasi web peminjaman ruangan dengan peran sebagai System Analyst, meliputi analisis kebutuhan pengguna, perancangan alur sistem, dan pemodelan proses bisnis.",
                    List.of("System Analysis", "UML", "Web")
            ));
        }
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getAllSkills() {
        return skills;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project newProject) {
        newProject.setId(null);
        if (newProject.getTeknologi() == null) {
            newProject.setTeknologi(List.of());
        }
        return projectRepository.save(newProject);
    }

    public Optional<Project> updateProject(Long id, Project updatedProject) {
        return projectRepository.findById(id).map(existing -> {
            existing.setJudul(updatedProject.getJudul());
            existing.setDeskripsi(updatedProject.getDeskripsi());
            existing.setTeknologi(
                    updatedProject.getTeknologi() != null ? updatedProject.getTeknologi() : List.of()
            );
            return projectRepository.save(existing);
        });
    }

    public boolean deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            return false;
        }
        projectRepository.deleteById(id);
        return true;
    }

    public ContactMessage saveMessage(ContactMessage message) {
        message.setId(null);
        message.setWaktuKirim(LocalDateTime.now());
        return contactMessageRepository.save(message);
    }

    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAll();
    }
}