# CBSE Result Management System (Spring Boot)

A full-stack web application developed using **Spring Boot** to manage student academic records and publish online exam results. It provides an instant roll-number-based result lookup portal for students along with complete record management, Excel export, and email notification features for administrators.

## 🚀 Features

### Student Portal:
- **Check Result:** Instant result search using Student Roll Number.
- **Marks Search:** Search and view subject-wise marks and student details.

### Admin & Management Features:
- **Authentication:** Secure Admin Login and Registration system with profile photo upload support.
- **Student Record CRUD:** Add new student records, view all student records, update marks/details, and delete records.
- **Email Notifications:** Integrated Java Mail Sender (`spring-boot-starter-mail`) to send result notifications via email.
- **Excel Export:** Export student data and records into Excel format.

## 🛠️ Tech Stack
- **Backend:** Java 25, Spring Boot 3.3.4, Spring Web, Spring Data JPA
- **Frontend:** HTML5, CSS3, JavaScript
- **Email Service:** Spring Boot Starter Mail
- **Build Tool:** Apache Maven
- **Embedded Server:** Apache Tomcat (Port `8081`)

## ⚙️ Setup & Installation
1. Clone the repository:
   ```bash
   git clone [https://github.com/Shailesh4839/CBSE-Result-Portal-SpringBoot.git](https://github.com/Shailesh4839/CBSE-Result-Portal-SpringBoot.git)
