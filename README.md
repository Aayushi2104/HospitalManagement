# 🏥 Hospital ERP System (JPA + Hibernate)

## 📌 Project Overview

This project is a Hospital ERP System built using **Java, JPA (Jakarta Persistence), Hibernate, and MySQL**.

The main objective of this project is to demonstrate real-world entity relationship mappings in JPA including:

- Unidirectional One-to-One
- Bidirectional One-to-Many
- Unidirectional One-to-Many
- Optional One-to-One
- Bidirectional Many-to-Many
- Cascade operations
- Lazy loading
- Dirty checking
- Join table management

---

## 🛠️ Technologies Used

- Java 17
- Hibernate ORM
- Jakarta Persistence (JPA)
- MySQL
- Maven
- IntelliJ IDEA

---

## 📂 Project Structure
```
HospitalAssignment
│
├── src/main/java/com/lpu/entity
│ ├── Appointment.java
│ ├── Department.java
│ ├── Doctor.java
│ ├── MedicalRecord.java
│ ├── Patient.java
│ ├── Prescription.java
│
├── src/main/java/com/lpu/service
│ ├── App.java
│ ├── AppointmentPrescriptionCRUD.java
│ ├── DepartmentDoctorCRUD.java
│ ├── DoctorAppointmentCRUD.java
│ ├── DoctorPatientCRUD.java
│ ├── PatientCRUD.java
│
├── src/main/resources/META-INF
│ └── persistence.xml
```
---

## 🧩 Entity Relationships Implemented

### 1️⃣ Patient ↔ MedicalRecord
- Type: Unidirectional One-to-One
- Owner: Patient
- Foreign key: `med_record_id` in patient table
- CascadeType.ALL used
- MedicalRecord does not reference Patient

---

### 2️⃣ Department ↔ Doctor
- Type: Bidirectional One-to-Many
- Owner: Doctor (@ManyToOne)
- Foreign key: `department_id` in doctor table
- Department uses `mappedBy`
- Helper methods used for synchronization

---

### 3️⃣ Doctor → Appointment
- Type: Unidirectional One-to-Many
- Foreign key: `doctor_id` in appointment table
- Appointment does not reference Doctor
- Navigation only from Doctor to Appointment

---

### 4️⃣ Appointment → Prescription
- Type: Optional One-to-One
- Foreign key: `prescription_id` in appointment table
- optional = true allows NULL values
- Demonstrates null-safe handling

---

### 5️⃣ Doctor ↔ Patient
- Type: Bidirectional Many-to-Many
- Join table: `patient_doctors`
- Owner side: Doctor
- CascadeType.PERSIST and MERGE used
- CascadeType.REMOVE avoided to prevent unintended deletions

---

## ⚙️ Advanced JPA Concepts Demonstrated

- Entity ownership rules
- mappedBy usage
- Join table management
- CascadeType.ALL vs PERSIST/MERGE
- Danger of CascadeType.REMOVE in Many-to-Many
- LazyInitializationException handling
- Fix using JOIN FETCH
- Dirty Checking mechanism
- Transaction management using EntityManager

---

## 🗄️ Database Tables Created

- patient
- medicalrecord
- department
- doctor
- appointment
- prescription
- patient_doctors (Join Table)

---

## ▶️ How to Run

1. Clone the repository
2. Configure database credentials in `persistence.xml`
3. Create MySQL database (if not auto-created)
4. Run any CRUD class from `com.lpu.service`
5. Verify tables in MySQL

---

## 📚 Learning Outcomes

Through this project, I learned:

- How JPA manages entity relationships
- How foreign keys are placed based on ownership
- How cascade operations work
- Difference between unidirectional and bidirectional mapping
- How Hibernate manages persistence context
- How Lazy loading works and how to fix related issues

---

## 👩‍💻 Author

Aayushi  
Computer Science Engineering Student
