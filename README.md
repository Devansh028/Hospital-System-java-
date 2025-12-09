# 🏥 Hospital / Clinic Patient Record System (Java)

![Java](https://img.shields.io/badge/Java-17-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Platform](https://img.shields.io/badge/Platform-Console-orange)
![Type](https://img.shields.io/badge/Type-Mini%20Project-blueviolet)

A complete **Hospital / Clinic Management System** built using **Core Java, OOP, Collections, and File Handling**.

This system includes:

- Patient Management
- Doctor Management
- Appointment Booking
- Full Data Persistence
- Clean OOP Structure

---

## 🚀 Features

### 👨‍⚕️ Patient Management

- Add Patient
- View Patients
- Search Patient by ID
- Auto-generate Patient IDs
- Stores disease / problem

### 🩺 Doctor Management

- Add Doctor
- View Doctors
- Search Doctor
- Store specialization
- Auto-generate Doctor IDs

### 📅 Appointment Management

- Book Appointment (Patient → Doctor)
- Prevent double-booking (same time, same doctor)
- View Appointments
- Auto-generate Appointment IDs

### 💾 File Persistence

Data stored in:

- `patients.txt`
- `doctors.txt`
- `appointments.txt`

Files auto-create if not present.

---

## 📁 Project Structure

HospitalSystem/
├── src/
│ ├── Patient.java
│ ├── Doctor.java
│ ├── Appointment.java
│ ├── HospitalService.java
│ └── Main.java
│
├── patients.txt
├── doctors.txt
├── appointments.txt
├── README.md
└── .gitignore

---

# ▶️ How to Run the Project

### **1️⃣ Open Terminal**

cd HospitalSystem

### **2️⃣ Create bin folder**

mkdir bin

### **3️⃣ Compile Java Files**

javac -d bin src/\*.java

### **4️⃣ Run the Application**

java -cp bin Main

---

## 🧪 Sample Menu

=== Hospital / Clinic Management System ===

Add Patient

View Patients

Search Patient

Add Doctor

View Doctors

Search Doctor

Book Appointment

View Appointments

Exit

---

## 🔮 Future Enhancements

- Appointment cancellation
- Export reports (CSV/Excel)
- Doctor schedule management
- Filter patients by disease
- GUI version (JavaFX / Swing)
- MySQL + JDBC backend upgrade

---

## ✨ Author

**Devansh Kumar**  
Java Developer | MERN Stack | Spring Boot
