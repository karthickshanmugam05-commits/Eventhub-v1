# EventHub – Advanced Event Management Platform

EventHub is a Java-based event management application developed using Spring Boot and MySQL. It helps users explore events, register as participants, and manage event information through a web interface.

## Features

- Create, view, search and delete events.
- Participant event registration.
- Registration details management.
- QR code generation for events.
- QR code download.
- Email confirmation for registrations.
- Duplicate registration prevention.
- Event capacity and available seat management.
- MySQL database integration.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.5.4 | Application framework |
| Spring Data JPA | Database operations |
| MySQL 8.0 | Database |
| HTML, CSS, JavaScript | Frontend |
| Maven | Dependency management |
| ZXing | QR code generation |
| Spring Mail | Email notifications |

## Project Structure

```text
demo-event-manager/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/event/demo/event/manager/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
└── README.md
```

## Setup Instructions

### 1. Requirements

- Java 17 or later
- MySQL Server 8.0
- Visual Studio Code or IntelliJ IDEA
- Git

### 2. Clone the Repository

```bash
git clone https://github.com/karthickshanmugam05-commits/Eventhub-v1.git
cd Eventhub-v1
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE event_db;
```

Configure your database credentials using environment variables:

```text
DB_USERNAME
DB_PASSWORD
```

### 4. Configure Email (Optional)

For Gmail SMTP notifications, configure:

```text
GMAIL_USERNAME
GMAIL_APP_PASSWORD
```

Keep credentials private. Never upload passwords to GitHub.

### 5. Run the Application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### 6. Open EventHub

```text
http://localhost:8083/
```

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/events` | View events |
| POST | `/api/events` | Create an event |
| GET | `/api/events/{id}` | View an event |
| DELETE | `/api/events/{id}` | Delete an event |
| GET | `/api/registrations/event/{eventId}` | View event registrations |
| GET | `/api/qr/event/{eventId}` | Generate/download event QR code |

## Developer

**Karthick Pandi**

GitHub: [karthickshanmugam05-commits](https://github.com/karthickshanmugam05-commits)

## Project

**EventHub – Advanced Event Management Platform**

Developed as a Java Full Stack project using Spring Boot, MySQL and modern web technologies.