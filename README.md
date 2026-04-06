## MedVault Backend (Spring Boot Project) 

## 📌 Project Overview

MedVault is a backend system designed to manage healthcare-related records such as patient data, appointments, and medical history.

This project demonstrates strong backend fundamentals including REST APIs, CRUD operations, structured data handling, and clean architecture.

## 🎯 Why This Project Fits the Given Scenario

Although the problem statement is based on a finance dashboard, MedVault follows a **similar backend structure**:

* Financial Records → Medical Records
* Transactions → Appointments / Patient Data
* Dashboard Summary → Medical Insights / Data retrieval
* Role-Based Access → Can be extended (Admin, Doctor, Viewer)

This shows the ability to design scalable backend systems across domains.

## 🛠️ Tech Stack

* Java
* Spring Boot
* REST APIs
* MySQL (or your DB)
* Maven
* Eclipse IDE

## ⚙️ Features Implemented

* Create, Read, Update, Delete (CRUD) operations
* RESTful API design
* Database integration
* Structured project architecture
* Exception handling (if implemented)


## 🔗 API Endpoints

### 📍 Patient / Record APIs

* `POST /add` → Add new record
* `GET /all` → Get all records
* `GET /{id}` → Get record by ID
* `PUT /update/{id}` → Update record
* `DELETE /delete/{id}` → Delete record

## 📊 Sample Data Fields

* Name
* Age
* Disease / Description
* Appointment Date
* Notes

## ▶️ How to Run the Project

1. Clone the repository
2. Open in Eclipse / IntelliJ
3. Configure database in `application.properties`
4. Run the Spring Boot application
5. Use Postman to test APIs

## ❗ Important Note

Sensitive information like database passwords has been removed for security reasons. Please configure your own database credentials before running.


## 🚀 Future Enhancements

* Role-Based Access Control (Admin, Doctor, Viewer)
* Authentication (JWT)
* Dashboard Analytics
* Pagination & Filtering
* Cloud Deployment

## 👩‍💻 Author

Kavya Sirugubattula
B.Tech CSE (AI & ML)
