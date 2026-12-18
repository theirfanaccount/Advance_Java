# ☕ Advance Java: My Backend Journey

My hands-on practice repo for **Advanced Java (Servlets, JDBC, MySQL)**, built step by step while I learn backend development in public. Each folder is one stage of the journey, and every stage builds on the last one.

> Follow my daily progress on LinkedIn with **#LearningInPublic**.

---

## 📂 What's Inside

| Folder | What I built | Key concepts |
|---|---|---|
| [`DAY19`](./DAY19) | HTML form + first Servlet that reads form data | Servlet basics, `web.xml` mapping, `getParameter()`, `service()` |
| [`DAY20`](./DAY20) | **First full-stack app**: student registration saved in MySQL | JDBC, DAO pattern, model class, `PreparedStatement`, `UNIQUE` constraint |
| [`DAY21-23`](./DAY21-23) | **Student Registration + Login system** with dashboard and logout | `HttpSession`, `doGet/doPost`, DAO interface, validation, XSS escaping, account blocking |

---

## 🧭 The Journey

```
Day 19                 Day 20                      Day 21–23
HTML ──► Servlet   →   HTML ──► Servlet ──► MySQL  →  Register + Login + Session + Dashboard
(print the name)       (save the data)              (a real flow with security rules)
```

---

## 📘 Day 19: First Servlet

A registration form (name, email, address, mobile) that posts to a servlet. The servlet reads the `name` parameter and replies "Registration Successful".

**Files:** `index.html`, `Servlet2.java`, `web.xml`

**What I learned**
- How an HTML form sends data to a servlet
- Mapping a URL to a servlet in `web.xml`
- Reading values with `req.getParameter("name")`
- Writing a response with `PrintWriter`
- Browser-side validation (`required`, 10-digit `pattern`)

---

## 📗 Day 20: First Full-Stack App

**Frontend ➡️ Backend ➡️ Database.** A student registration form whose data is saved in MySQL.

```
index.html  ──►  Register (Servlet)  ──►  StudentsImp (DAO)  ──►  MySQL: students
```

**Structure**
```
DAY20/
├── java/com/irfan/
│   ├── Register.java            # servlet: reads form, calls the DAO
│   ├── DAO/StudentDAO.java      # interface
│   ├── DAOImp/StudentsImp.java  # JDBC insert code
│   ├── model/Students.java      # model (POJO)
│   └── utility/DBConnection.java
└── webapp/
    ├── index.html
    └── web.xml
```

**Database**
```sql
CREATE DATABASE register;
USE register;

CREATE TABLE students (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    address     VARCHAR(255),
    phoneNumber VARCHAR(10)
);
```

**What I learned**
- One `UNIQUE` rule in the database protects data even if the Java code has a bug
- The DAO pattern keeps SQL out of the servlet
- A real error message in the Tomcat console tells you exactly what went wrong

---

## 📙 Day 21–23: Registration + Login System

The Day 20 app grown into a complete flow: **Register ➡️ Login ➡️ Dashboard ➡️ Logout**.

### ✨ Features
- Registration with server-side validation (empty fields, password match, valid year and semester)
- Duplicate checks for **email, roll number and registration number**, in Java plus `UNIQUE` constraints in MySQL
- Login with email and password
- **Session-protected dashboard** that redirects to login when there is no session
- **Account blocking** after 3 wrong passwords
- Friendly messages like "Wrong password. 2 attempt(s) remaining."
- Logout that invalidates the session

### 🗂️ Structure
```
DAY21-23/
├── java/com/irfan/
│   ├── Servlet/
│   │   ├── RegisterServlet.java    # registration logic
│   │   ├── LoginServlet.java       # login + failed-attempt counting
│   │   ├── DashbordServlet.java    # protected page
│   │   └── LogoutServlet.java      # ends the session
│   ├── DAO/StudentDAO.java         # interface: all DB operations
│   ├── DAOImp/StudentDAOImpl.java  # all JDBC / SQL code
│   ├── model/Student.java          # POJO
│   └── util/DBConnection.java      # JDBC connection
└── webapp/
    ├── index.html                  # login page
    ├── register.html               # registration page
    ├── css/style.css
    └── WEB-INF/
        ├── web.xml                 # URL mappings
        └── lib/mysql-connector-j-*.jar
```

### 🔗 URLs

| URL | Method | Purpose |
|---|---|---|
| `/register` | POST | Register a student |
| `/login` | POST | Log in |
| `/dashboard` | GET | Student details (login required) |
| `/logout` | GET | Log out |

### 🗄️ Database
```sql
CREATE DATABASE college;
USE college;

CREATE TABLE student_details (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    name                VARCHAR(100) NOT NULL,
    email               VARCHAR(100) NOT NULL UNIQUE,
    roll_number         VARCHAR(50)  NOT NULL UNIQUE,
    registration_number VARCHAR(50)  NOT NULL UNIQUE,
    branch              VARCHAR(100),
    study_year          INT,
    semester            INT,
    password            VARCHAR(255) NOT NULL,
    failed_attempts     INT     DEFAULT 0,
    is_blocked          BOOLEAN DEFAULT FALSE
);
```

### 🧠 Concepts Used
1. **HttpSession**: the server remembers who is logged in
2. **doGet vs doPost**: form data goes by POST, and a direct GET is redirected to the form
3. **DAO interface + implementation**: servlets never touch SQL
4. **PreparedStatement**: `?` placeholders prevent SQL injection
5. **try-with-resources**: connections close automatically
6. **XSS protection**: user data is HTML-escaped before it's printed on the dashboard
7. **Redirect + message codes**: for example `index.html?msg=wrongpass&left=2`
8. **Two-layer duplicate checks**: Java first, MySQL `UNIQUE` as the safety net
9. **`web.xml` mapping**: each URL is mapped to its servlet

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java, Jakarta Servlets |
| Database | MySQL via JDBC |
| Server | Apache Tomcat 10+ |
| Pattern | DAO + model (POJO) |

---

## 🚀 How to Run

**Prerequisites:** JDK 11+, Apache Tomcat 10+ (uses the `jakarta.servlet` package), MySQL 8+, and an IDE such as Eclipse or IntelliJ.

1. **Clone the repo**
   ```bash
   git clone https://github.com/theirfanaccount/Advance_Java.git
   ```
2. **Create the database** using the SQL for the day you want to run.
3. **Set your MySQL credentials** in that day's `DBConnection.java`:
   ```java
   private static final String USER = "your_mysql_user";
   private static final String PASS = "your_mysql_password";
   ```
4. **Create a Dynamic Web Project** in your IDE and copy that day's `java/` and `webapp/` folders into it.
5. **Add the MySQL connector jar** to `WEB-INF/lib` (Day 21–23 already includes one).
6. **Deploy on Tomcat** and open `http://localhost:8080/<project-name>/`.

> ⚠️ Never commit your real database password. Use your own local credentials only.

---

## 🔮 Roadmap

- [ ] **Hash passwords** (PBKDF2 / BCrypt) instead of storing plain text
- [ ] Move DB credentials to environment variables
- [ ] Redirect from `RegisterServlet` with proper messages instead of plain HTML
- [ ] Use a Servlet **Filter** for the login check
- [ ] Add JDBC connection pooling
- [ ] Rebuild the app with **Spring Boot + Spring Security**
- [ ] Deploy online

---

## ⚠️ Known Limitations

This is a learning project, so some things are intentionally simple:
- Passwords are currently stored as plain text. Hashing is next on my list.
- Day 19–20 use `service()`, and Day 21–23 move to `doGet()` / `doPost()`.
- Database credentials are hardcoded in `DBConnection.java`.

---

## 👤 Author

**Irfan**
- GitHub: [@theirfanaccount](https://github.com/theirfanaccount)
- LinkedIn: https://www.linkedin.com/in/mir0439/

⭐ If this helped you, give the repo a star!
