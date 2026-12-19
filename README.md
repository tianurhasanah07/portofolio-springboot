# Portofolio Spring Boot & REST API

Aplikasi web portofolio pribadi berbasis **Java Spring Boot** dan **Thymeleaf** yang dilengkapi **RESTful API** untuk data profil, keahlian, manajemen proyek (CRUD), serta pengiriman pesan kontak.

## Identitas Pengembang
- **Nama:** Tiah Nur Hasanah
- **NIM:** 202515057
- **Program Studi:** Teknologi Rekayasa Perangkat Lunak
- **Institusi:** Politeknik Kelapa Sawit Citra Widya Edukasi
- **Email:** tiahnur@mhs.cwe.ac.id
- **GitHub:** https://github.com/tianurhasanah07

## Teknologi yang Digunakan
- **Backend:** Java, Spring Boot, Spring Web, Bean Validation, Spring Data JPA
- **Frontend:** Thymeleaf, HTML, CSS
- **Database:** MySQL (disesuaikan pada `application.properties`)
- **Pengujian API:** HTTPie CLI

## Struktur Proyek
```text
src/main/java/com/example/portofolio/
├── controller/
├── model/
│   ├── ContactMessage.java
│   ├── Profile.java
│   ├── Project.java
│   └── Skill.java
├── repository/
│   ├── ContactMessageRepository.java
│   └── ProjectRepository.java
├── service/
│   └── PortofolioService.java
└── PortofolioApplication.java
src/main/resources/
├── static/images/profile.jpg
├── templates/
└── application.properties

## Cara Menjalankan Aplikasi

1. **Prasyarat**
   - Java (JDK 17/21 sesuai `pom.xml`) terpasang.
   - MySQL aktif dan database sudah dibuat (atau sesuaikan konfigurasi di `src/main/resources/application.properties`).
   - HTTPie CLI terpasang (opsional, untuk pengujian endpoint).

2. **Clone Repositori**
   ```bash
   git clone https://github.com/tianurhasanah07/portofolio-springboot.git
cd portofolio-springboot
