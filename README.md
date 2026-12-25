# 🏨 Hotel Management System

A Java-based desktop application for managing hotel operations such as customer check-in/check-out, room booking, room availability, and staff management. Built using **Java Swing** for the GUI and **MySQL** for the backend database.

---

## 📌 Features

- ✅ Customer Check-in and Check-out
- 🛏️ Room Booking and Availability Tracking
- 🔒 Double Booking Prevention
- 👥 Employee Management
- 🚗 Driver Management
- 🏨 Room Management
- 🔎 Search Rooms by Type and Availability
- 📋 Customer Information Management
- 🧹 Room Status Updates
- 🔐 Login and Authentication System
- 📊 Admin and Reception Dashboards

---

## 💻 Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application Programming |
| Java Swing | Frontend / GUI |
| MySQL | Backend Database |
| JDBC | Database Connectivity |
| MySQL Workbench | Database Management |
| IntelliJ IDEA | Development Environment |

---

## 🏗️ Project Structure

```text
hotel-management-system/
│
├── src/
│   ├── Hotel/                    # Java source code
│   └── icon/                     # Images and application icons
│
├── .gitignore                    # Git ignored files
├── README.md                     # Project documentation
```

---

## ⚙️ Database Configuration

1. Install and start MySQL Server.
2. Open MySQL Workbench.
3. Create the database:

```sql
CREATE DATABASE hotelMS;
```

4. Create the required tables.
5. Configure the `HOTEL_DB_PASSWORD` environment variable with your MySQL password.



---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/Jahangir-ali-74/hotel-management-system.git
```

2. Open the project in IntelliJ IDEA.
3. Configure the JDK.
4. Add MySQL Connector/J and `rs2xml.jar` to the project libraries if required.
5. Configure your MySQL environment variable.
6. Start MySQL Server.
7. Run the `Splash` class.

---

## 🔐 Security

Use fictional customer and employee details while testing.

---

