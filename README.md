# 🔥 HotDevJobs - Job Portal Application

A full-stack job portal web application built with **Spring Boot** and **Thymeleaf**. Connects job seekers with recruiters through a clean, modern interface.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.0-green?style=flat-square&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.2.0-purple?style=flat-square&logo=bootstrap)
![jQuery](https://img.shields.io/badge/jQuery-3.6.0-blue?style=flat-square&logo=jquery)
![Font Awesome](https://img.shields.io/badge/Font%20Awesome-6.1.0-339AF0?style=flat-square&logo=fontawesome)

---

## 📋 Features

### For Job Seekers
- Register and create a professional profile
- Search jobs by title, keyword, or location
- View detailed job descriptions
- Apply to jobs with one click
- Save/bookmark jobs for later
- Upload resume (PDF) and profile photo
- Add and manage skills with experience levels

### For Recruiters
- Register and set up company profile
- Post new job listings with full details (type, salary, remote, experience level)
- View all posted jobs with candidate count
- See list of applicants for each job
- Edit company account and profile photo

### General
- Role-based authentication (Job Seeker / Recruiter)
- Global job search (accessible without login)
- Responsive UI with Bootstrap 5
- Secure password hashing with BCrypt
- Custom error handling pages
- File upload support for resumes and photos

---

## 🛠️ Tech Stack

| Layer | Technology | Version |
|-------|-----------|---------|
| Backend | Spring Boot | 4.0.0 |
| Web | Spring MVC | (managed by Spring Boot) |
| Security | Spring Security | (managed by Spring Boot) |
| ORM | Spring Data JPA + Hibernate | (managed by Spring Boot) |
| Templating | Thymeleaf + Thymeleaf Extras Spring Security 6 | (managed by Spring Boot) |
| Frontend | Bootstrap | 5.2.0 |
| Icons | Font Awesome | 6.1.0 |
| JS | jQuery | 3.6.0 |
| Database | MySQL | 8.0+ |
| Database Driver | MySQL Connector/J | (managed by Spring Boot) |
| Build | Maven | 3.8+ |
| Auth | Spring Security with BCrypt | (managed by Spring Boot) |
| Validation | Jakarta Bean Validation | (managed by Spring Boot) |
| Java | JDK | 17 |

---

## 📁 Project Structure

```
src/main/java/com/portal/jobportal/
├── config/
│   ├── CustomAuthenticationSuccessHandler.java
│   ├── GlobalExceptionHandler.java
│   ├── WebMvcConfig.java
│   └── WebSecurityConfig.java
├── controller/
│   ├── HomeController.java
│   ├── JobPostActivityController.java
│   ├── JobSeekerProfileController.java
│   ├── RecruiterProfileController.java
│   └── UsersController.java
├── entity/
│   ├── JobCompany.java
│   ├── JobLocation.java
│   ├── JobPostActivity.java
│   ├── JobSeekerApply.java
│   ├── JobSeekerProfile.java
│   ├── JobSeekerSave.java
│   ├── RecruiterProfile.java
│   ├── Skills.java
│   ├── Users.java
│   └── UsersType.java
├── repository/
│   ├── JobCompanyRepository.java
│   ├── JobLocationRepository.java
│   ├── JobPostActivityRepository.java
│   ├── JobSeekerApplyRepository.java
│   ├── JobSeekerProfileRepository.java
│   ├── JobSeekerSaveRepository.java
│   ├── RecruiterProfileRepository.java
│   ├── UsersRepository.java
│   └── UsersTypeRepository.java
├── services/
│   ├── CustomUserDetailsService.java
│   ├── JobPostActivityService.java
│   ├── JobSeekerApplyService.java
│   ├── JobSeekerProfileService.java
│   ├── JobSeekerSaveService.java
│   ├── RecruiterProfileService.java
│   ├── UsersService.java
│   └── UsersTypeServie.java
├── util/
│   └── CustomUserDetails.java
└── JobportalApplication.java
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.8+ (or use the included Maven Wrapper `mvnw`)

### 1. Clone the repository

```bash
git clone https://github.com/your-username/Job-Portal.git
cd Job-Portal
```

### 2. Set up MySQL database

Just create the database and user — that's it. All tables and seed data are created automatically on app startup.

```sql
CREATE DATABASE dbjobportal;
CREATE USER 'jobportal'@'localhost' IDENTIFIED BY 'jobportal';
GRANT ALL PRIVILEGES ON dbjobportal.* TO 'jobportal'@'localhost';
FLUSH PRIVILEGES;
```

> **Note:** The user types (Recruiter & Job Seeker) are automatically inserted when the application starts for the first time via `DataInitializer.java`. No manual inserts needed.

### 3. Configure application (optional)

Edit `src/main/resources/application.yaml` if your MySQL credentials differ:

```yaml
spring:
  datasource:
    username: jobportal
    password: jobportal
    url: jdbc:mysql://localhost:3306/dbjobportal
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

Or on Windows:

```cmd
mvnw.cmd spring-boot:run
```

### 5. Open in browser

```
http://localhost:8080
```

---

## 📸 Application Flow

```
Landing Page (/) → Search jobs publicly
         ↓
Register (/register) → Choose: Job Seeker or Recruiter
         ↓
Login (/login) → Authenticated dashboard
         ↓
┌─────────────────────────────────────────┐
│  Job Seeker                             │  Recruiter
│  • Browse & search jobs                 │  • Post new jobs
│  • View job details                     │  • View posted jobs
│  • Apply to jobs                        │  • See applicants
│  • Save/bookmark jobs                   │  • Edit company profile
│  • Edit profile & skills                │
│  • Upload resume                        │
└─────────────────────────────────────────┘
```

---

## 🔐 Security

- All passwords are hashed using BCrypt
- Role-based access control (Recruiter vs Job Seeker)
- Protected routes require authentication
- Public routes: home page, global search, login, register
- Custom authentication success handler redirects based on role

---

## 📝 API Endpoints

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/` | Public | Landing page |
| GET | `/global-search/` | Public | Search jobs |
| GET | `/register` | Public | Registration form |
| POST | `/register/new` | Public | Create account |
| GET | `/login` | Public | Login page |
| GET | `/dashboard/` | Auth | Dashboard (role-aware) |
| GET | `/dashboard/add` | Recruiter | Post job form |
| POST | `/dashboard/add` | Recruiter | Submit new job |
| GET | `/job-details-apply/{id}` | Auth | Job details page |
| POST | `/job-details-apply/apply/{id}` | Job Seeker | Apply to job |
| POST | `/job-details-apply/save/{id}` | Job Seeker | Save/bookmark job |
| GET | `/saved-jobs/` | Job Seeker | View saved jobs |
| GET | `/saved-jobs/remove/{id}` | Job Seeker | Remove saved job |
| GET | `/job-seeker-profile/` | Job Seeker | Edit profile page |
| POST | `/job-seeker-profile/update` | Job Seeker | Update profile |
| GET | `/recruiter-profile/` | Recruiter | Edit account page |
| POST | `/recruiter-profile/update` | Recruiter | Update account |
| GET | `/logout` | Auth | Logout |

---

## 🗄️ Database Schema

```
users_type (1) ──── (N) users
users (1) ──── (1) job_seeker_profile
users (1) ──── (1) recruiter_profile
job_seeker_profile (1) ──── (N) skills
job_seeker_profile (1) ──── (N) job_seeker_apply
job_seeker_profile (1) ──── (N) job_seeker_save
job_post_activity (1) ──── (N) job_seeker_apply
job_post_activity (1) ──── (N) job_seeker_save
job_post_activity (N) ──── (1) job_location
job_post_activity (N) ──── (1) job_company
job_post_activity (N) ──── (1) users (posted_by)
```

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 🙏 Acknowledgements

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Thymeleaf](https://www.thymeleaf.org/)
- [Bootstrap](https://getbootstrap.com/)
- [Font Awesome](https://fontawesome.com/)
