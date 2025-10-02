# VetClinic (JSP/Servlets + MySQL on Tomcat 10)

A simple Java web app to **register dogs**, **list dogs**, and **send a confirmation email** using Jakarta Mail.  
Built for Jakarta EE 9+ (Tomcat 10), JSP, Servlets, JDBC (MySQL).

---

## Features
- Register a dog (name, breed, age, owner email)
- Persist to MySQL (`dogs` table)
- Send a confirmation email to the owner
- View registered dogs

## Tech Stack
- **Java 17**
- **Tomcat 10.x** (Jakarta Servlet API)
- **JSP + Servlets**
- **MySQL 8.x** via JDBC
- **Jakarta Mail 2.0.1** and **Jakarta Activation 2.0.1**

---

## Project Layout
> Don’t add a servlet-api jar—Tomcat provides it.

## Prerequisites
- JDK 17
- Tomcat 10.x
- MySQL 8.x

## Database Setup
1. Start MySQL and run:
   ```sql
   SOURCE /absolute/path/to/sql/vetclinic_db.sql;
