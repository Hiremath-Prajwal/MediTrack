# 🏥 MediTrack — Clinic Management System
A lightweight Java-based application that manages **Patients, Doctors, Appointments, and Billing** using CSV-based storage.  
Designed for clarity, modularity, and clean OOP structure with services, entities, utilities, and validators.

---

## 📌 Features

### 👨‍⚕️ Doctor Management
- Add doctor
- Update doctor
- Delete doctor
- List and search doctors
- CSV-based storage

### 🧑‍💼 Patient Management
- Add patient
- Update patient
- Delete patient
- List and search patients

### 📅 Appointment Management
- Create appointment
- List appointments
- Delete/update appointment
- Links doctor ↔ patient
- Auto-generates **Bill Summary**

### 🧾 Billing
- Generates **BillSummary** for each appointment
- Contains doctor name, patient name, appointment ID, and amount

### 🧰 Utilities
- Custom Validator
- Simple in-memory DataStore
- CSV reader/writer helpers

---

## 📦 Project Structure

MediTrack/
│
├── src/main/java/com/airtribe/meditrack/
│ ├── Main.java
│ ├── entity/
│ ├── service/
│ ├── util/
│ ├── exception/
│ └── test/TestRunner.java
│
├── data/
│ ├── doctors.csv
│ ├── patients.csv
│ └── appointments.csv
│
└── docs/
├── JVM_Report.md
├── Setup_Instructions.md
└── Design_Decisions.md



---

## 🚀 Getting Started

### 1. **Prerequisites**
- Java **17+**
- IntelliJ IDEA (recommended)
- Optional: Maven 3.8+

### 2. **Setup**
Clone the repository:

```bash
git clone https://github.com/<your-username>/MediTrack.git
cd MediTrack

🚀 How to Run
1️⃣ Prerequisites

Java 17 or above

Any IDE (IntelliJ, Eclipse, VS Code) or terminal

2️⃣ Clone the Repository
git clone https://github.com/yourusername/MediTrack.git
cd MediTrack

3️⃣ Compile the Project
javac -d out src/com/airtribe/meditrack/**/*.java

4️⃣ Run Main Application
java -cp out com.airtribe.meditrack.Main

5️⃣ Run Manual Tests
java -cp out TestRunner

🎯 Sample Output
=== MediTrack System Demo ===

Doctors:
- D101: Dr. Arjun, Cardiology
- D102: Dr. Sharma, Neurology

Patients:
- P101: Rashmi, Female
- P102: Karthik, Male

Appointments:
- A101 with Doctor D101 for Patient P101 on 2025-02-15 at 10:00
- A102 with Doctor D102 for Patient P102 on 2025-02-16 at 11:30

Rescheduled A101:
- A101 on 2025-02-17 at 14:00

Canceled A102: true

Generated Bill:
- Bill ID: BILL-A101
- Amount: 1000.0
- Total with tax: 1050.0

=== Demo Completed ===

