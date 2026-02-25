# Student Automation System (Java Swing & OOP)

A desktop-based student automation system developed using **Java Swing**.  
The application supports **multiple user roles** (Student / Teacher) and includes **course management** and **attendance tracking** features.

## Features
- Swing-based graphical user interface (GUI)
- Role-based structure (Student / Teacher)
- Course management (create / list / manage)
- Attendance tracking (present / absent records)
- OOP design with class hierarchy (encapsulation, inheritance)

## Tech Stack
- Java
- Java Swing
- Object-Oriented Programming (OOP)

## How to Run
1. Open the project in your IDE (NetBeans / IntelliJ / Eclipse).
2. Run:
   - `GirisEkrani.java` (contains the `main` method)

## Project Structure
- `Kullanici` (base/abstract user model)
- `Ogrenci` and `Ogretmen` (role-based classes)
- `Ders` (course model)
- `DevamsizlikKaydi` (attendance record model)
- `GirisEkrani`, `OgrenciEkrani`, `OgretmenEkrani` (Swing UI screens)
