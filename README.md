# 🚗 Real-Time Ride Sharing Application

> A web-based ride booking system built with Advanced Java — simulating real-world transport services like Uber/Ola using Servlets, JSP, JDBC, and MySQL.

---

## 📌 Overview

This project is a **Real-Time Ride Sharing Application** developed using core Advanced Java technologies. It enables users to register, log in, and book rides between locations through a dynamic web interface backed by a relational database.

---

## 🎯 Objectives

- Build a fully functional web-based ride booking system
- Implement the **MVC (Model-View-Controller)** architecture
- Develop secure **user authentication** with session management
- Integrate a Java application with a **MySQL database** via JDBC
- Perform complete **CRUD operations** on ride and user data

---

## ✨ Features

| Feature | Description |
|---|---|
| 👤 User Registration | New users can create an account |
| 🔐 User Login | Secure login with session tracking |
| 🚕 Book a Ride | Select pickup and drop-off locations |
| 🔄 Session Management | Persistent login across pages |
| 🗄️ Database Connectivity | Real-time data storage via MySQL |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java (Advanced Java) |
| Backend | Servlets |
| Frontend | JSP (Java Server Pages) |
| Database | MySQL |
| DB Connector | JDBC |
| Server | Apache Tomcat |

---

## 📂 Project Structure

```
Real-Time-Ride-Sharing-App/
│
├── src/
│   ├── controller/        # Servlet classes (request handling)
│   ├── dao/               # Data Access Objects (DB logic)
│   ├── model/             # Java Beans — User, Ride
│   └── util/              # Utility/helper classes
│
├── WEB-INF/
│   └── web.xml            # Deployment descriptor
│
├── database/
│   └── schema.sql         # Database schema & seed data
│
├── register.jsp           # Registration page
├── login.jsp              # Login page
├── home.jsp               # Dashboard / Home page
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites
- Java JDK 8+
- Apache Tomcat 9+
- MySQL 8+
- Any Java IDE (Eclipse / IntelliJ)

### Setup Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/Real-Time-Ride-Sharing-App.git
   ```

2. **Configure the database**
   - Open MySQL and run the schema file:
   ```bash
   mysql -u root -p < database/schema.sql
   ```

3. **Update DB credentials**
   - Edit the connection settings in `src/util/DBConnection.java`:
   ```java
   String url = "jdbc:mysql://localhost:3306/ridesharing";
   String user = "your_username";
   String password = "your_password";
   ```

4. **Deploy on Tomcat**
   - Import the project into your IDE
   - Add it to a Tomcat server instance
   - Start the server and navigate to `http://localhost:8080/Real-Time-Ride-Sharing-App/`

---

## 🧠 Core Concepts

### MVC Architecture
```
Model      →  User.java, Ride.java        (Data & Business Logic)
View       →  register.jsp, login.jsp     (UI Layer)
Controller →  LoginServlet.java, etc.     (Request Handling)
```

### JDBC
Used to establish connections and execute SQL queries between the Java application and MySQL.

### Servlets
Handle all HTTP requests and responses — acting as the bridge between JSP views and the database layer.

### JSP
Dynamic web pages that render user-specific content (dashboards, booking forms, confirmations).

### Session Management
`HttpSession` is used to track logged-in users across multiple pages and protect routes from unauthorized access.

---

## 👥 Team Contributions

| Name | Roll No. | Contribution |
|---|---|---|
| Ayushi Saroha | 24BCE10276 | Backend Development (DAO + DB) |
| Yatharth Vishal Saini | 24BCE11349 | Frontend Development (JSP) |
| Eklavya Shridhar Shinde | 23BCE11199 | Controller Logic (Servlets) |
| Aayush Kumar Shantam | 24BCE10730 | Database Design |
| Tarun | 23BCE10932 | Testing & Documentation |

---

## 📊 Outcome

- ✅ Built a complete full-stack Java web application
- ✅ Applied MVC design pattern in a real project
- ✅ Implemented ride booking logic end-to-end
- ✅ Gained hands-on experience with JDBC and database integration

---

## 🏁 Conclusion

This project demonstrates how modern ride-sharing systems can be simulated using Java web technologies. It provided the team with practical experience in building scalable, database-driven web applications following industry-standard architectural patterns.

---

<p align="center">Made with ☕ and Java · VIT Bhopal University</p>
