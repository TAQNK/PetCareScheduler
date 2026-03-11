# PetCareScheduler 🐾

A **Java console-based application** for managing pet registrations and scheduling veterinary or care appointments.
The system allows users to register pets, schedule appointments, view appointment history, generate reports, and store data persistently using Java File I/O.

---

## 📌 Features

### 1. Pet Registration

* Register new pets with details:

  * Pet ID
  * Pet Name
  * Breed
  * Pet Age
  * Owner Age
  * Contact Information
  * Registration Date

### 2. Appointment Scheduling

* Schedule appointments for registered pets.
* Store appointment details:

  * Appointment Type
  * Appointment Date
  * Appointment Time

### 3. Display Records

Users can view:

* All registered pets
* All appointments for a specific pet
* Upcoming appointments for all pets
* Past appointment history for each pet

### 4. Reports Generation

The system generates useful reports including:

* Pets with **appointments scheduled in the next 7 days**
* Pets **overdue for a veterinary visit** (no vet visit in the last 6 months)

### 5. Data Persistence

* Pet profiles and appointment records are stored using **Java Object Serialization**
* Data is saved into a file:

```
petsData.ser
```

* Data is automatically loaded when the program starts.

---

## 🛠️ Technologies Used

* **Java**
* **Object-Oriented Programming (OOP)**
* **Java Collections Framework (HashMap, ArrayList)**
* **Java Date and Time API**

  * `LocalDate`
  * `LocalTime`
* **Java File I/O**
* **Serialization**

---

## 📂 Project Structure

```
PetCareScheduler/
│
├── Appointment.java
├── Pet.java
├── PetCareScheduler.java
├── petsData.ser
└── README.md
```

### File Descriptions

| File                    | Description                                          |
| ----------------------- | ---------------------------------------------------- |
| `Appointment.java`      | Defines appointment details for pets                 |
| `Pet.java`              | Stores pet information and appointment list          |
| `PetCareScheduler.java` | Main program that manages user interaction and logic |

---

## ▶️ How to Run the Project

### 1. Compile the project

```bash
javac *.java
```

### 2. Run the program

```bash
java PetCareScheduler
```

---

## 📋 Menu Options

```
=== PetCareScheduler ===

1. Register Pet
2. Schedule Appointment
3. Store Data
4. Display Pets / Appointments
5. Generate Reports
6. Save and Exit
```

---

## 📊 Example Output

```
=== PetCareScheduler ===
1. Register Pet
2. Schedule Appointment
3. Store Data
4. Display Pets
5. Generate Report
6. Save and Exit
```

---

## 🚀 Future Improvements

Possible enhancements for the system:

* Add **search pet functionality**
* Allow **editing or deleting appointments**
* Export data to **CSV or JSON**
* Build a **GUI version using Java Swing or JavaFX**
* Add **database support (MySQL / PostgreSQL)**

---

## 📚 Learning Outcomes

This project demonstrates:

* Java OOP design
* Working with Java Collections
* Handling Date and Time in Java
* File handling and serialization
* Building menu-driven console applications

---

## 👨‍💻 Author

**Tanishq Pal**

GitHub: https://github.com/TAQNK

---

⭐ If you like this project, consider giving it a star on GitHub!
