# 🐛 Bug Tracker Security Basic Auth

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Educational-yellow.svg)](#license)

A comprehensive Spring Boot REST API application designed for efficient bug tracking and management with robust security features and advanced pagination capabilities.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Database Configuration](#database-configuration)
- [Security](#security)
- [Testing](#testing)
- [Deployment](#deployment)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

This Bug Tracker application provides a RESTful API for managing software bugs and issues. Built with Spring Boot, it offers secure authentication, comprehensive filtering, pagination, and sorting capabilities. The application is designed following enterprise-level best practices and clean architecture principles.

### Key Highlights

- **Secure Authentication**: HTTP Basic Authentication with configurable credentials
- **Advanced Filtering**: Multi-parameter search and filtering capabilities
- **Pagination Support**: Efficient data retrieval with customizable page sizes
- **Null-Safe Sorting**: Robust sorting with proper null value handling
- **RESTful Design**: Clean, intuitive API endpoints following REST conventions
- **In-Memory Database**: Quick setup with H2 database for development and testing

## ✨ Features

### Core Functionality
- ✅ **CRUD Operations** - Complete bug lifecycle management
- ✅ **Advanced Search** - Multi-criteria filtering (title, status, assignee, project)
- ✅ **Pagination & Sorting** - Efficient data retrieval with customizable parameters
- ✅ **Null-Safe Operations** - Proper handling of null values in sorting
- ✅ **Custom Indexing** - Flexible pagination with custom starting indices

### Security Features
- 🔐 **HTTP Basic Authentication** - Secure endpoint access
- 🛡️ **Spring Security Integration** - Enterprise-grade security framework
- 🔑 **Configurable Credentials** - Easy credential management through properties

### Data Management
- 📊 **Metadata Retrieval** - Comprehensive pagination information
- 🗃️ **H2 Database** - Lightweight, in-memory database for rapid development
- 📈 **Performance Optimized** - Efficient queries with JPA repositories

## 🏗️ Architecture

The application follows a layered architecture pattern:

```
┌─────────────────┐
│   Controller    │ ← REST API Layer
├─────────────────┤
│    Service      │ ← Business Logic Layer
├─────────────────┤
│   Repository    │ ← Data Access Layer
├─────────────────┤
│    Entity       │ ← Data Model Layer
└─────────────────┘
```

### Design Patterns Used
- **Repository Pattern** - Data access abstraction
- **DTO Pattern** - Data transfer optimization
- **Dependency Injection** - Loose coupling and testability
- **Builder Pattern** - Clean object construction (via Lombok)

## 🛠️ Technologies Used

### Backend Framework
- **Spring Boot 3.5.4** - Application framework and auto-configuration
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Data persistence and repository abstraction
- **Spring Web** - RESTful web services

### Database & ORM
- **H2 Database** - In-memory database for development
- **Hibernate** - Object-relational mapping
- **JPA** - Java Persistence API

### Development Tools
- **Lombok** - Boilerplate code reduction
- **Maven** - Dependency management and build automation
- **Java 17+** - Programming language and runtime

## 🚀 Getting Started

### Prerequisites

Ensure you have the following installed on your system:

| Tool | Version | Download Link |
|------|---------|---------------|
| Java JDK | 17+ | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/) |
| Maven | 3.6+ | [Apache Maven](https://maven.apache.org/download.cgi) |
| Git | Latest | [Git SCM](https://git-scm.com/downloads) |

### Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd bugtrackersecuritybasicauth
   ```

2. **Verify Java Installation**
   ```bash
   java -version
   # Should show Java 17 or higher
   ```

3. **Verify Maven Installation**
   ```bash
   mvn -version
   # Should show Maven 3.6 or higher
   ```

4. **Build the Application**
   ```bash
   mvn clean compile
   ```

5. **Run Tests** (Optional)
   ```bash
   mvn test
   ```

6. **Start the Application**
   ```bash
   mvn spring-boot:run
   ```

### Application Startup

Once started successfully, you'll see:
```
🚀 Application started on: http://localhost:8092
📊 H2 Console available at: http://localhost:8092/h2-console
🔐 Authentication required: admin/password
```

### Quick Health Check

Verify the application is running:
```bash
curl -u admin:password http://localhost:8092/bugs/all
```

## 📚 API Documentation

### Authentication

All endpoints require HTTP Basic Authentication:

| Credential | Value |
|------------|-------|
| **Username** | `admin` |
| **Password** | `password` |
| **Header** | `Authorization: Basic YWRtaW46cGFzc3dvcmQ=` |

### Base URL
```
http://localhost:8092
```

### Endpoints Overview

#### 📋 Bug Management Operations

| Method | Endpoint | Description | Parameters | Response Type |
|--------|----------|-------------|------------|---------------|
| `GET` | `/bugs/all` | Retrieve all bugs | None | `List<BugResponseDTO>` |
| `GET` | `/bugs/status/{status}` | Filter by status | `status` (path) | `List<BugResponseDTO>` |
| `GET` | `/bugs/assignee/{assignee}` | Filter by assignee | `assignee` (path) | `List<BugResponseDTO>` |
| `GET` | `/bugs/project/{project}` | Filter by project | `project` (path) | `List<BugResponseDTO>` |
| `GET` | `/bugs/title/{title}` | Filter by title | `title` (path) | `List<BugResponseDTO>` |

#### 📄 Pagination & Sorting Operations

| Method | Endpoint | Description | Parameters | Response Type |
|--------|----------|-------------|------------|---------------|
| `GET` | `/bugs/page` | Paginated bugs | `page`, `size`, `sort` (query) | `Page<BugResponseDTO>` |
| `GET` | `/bugs/metadata` | Pagination metadata | `page`, `size` (query) | `MetaData` |
| `GET` | `/bugs/changedefaultindex` | Custom pagination | `pageNumber`, `size` (query) | `Page<BugResponseDTO>` |
| `GET` | `/bugs/sorted-nulls` | Null-safe sorting | `page`, `size` (query) | `Page<BugResponseDTO>` |

#### 🔍 Search Operations

| Method | Endpoint | Description | Parameters | Response Type |
|--------|----------|-------------|------------|---------------|
| `GET` | `/bugs/search` | Multi-criteria search | `title`, `status`, `assignee`, `page`, `size` (query) | `Page<BugResponseDTO>` |

### 📝 Detailed API Examples

#### Basic Operations

**Get All Bugs**
```bash
curl -X GET \
  -u admin:password \
  http://localhost:8092/bugs/all
```

**Filter by Status**
```bash
curl -X GET \
  -u admin:password \
  http://localhost:8092/bugs/status/OPEN
```

**Filter by Assignee**
```bash
curl -X GET \
  -u admin:password \
  http://localhost:8092/bugs/assignee/john.doe
```

#### Advanced Search & Pagination

**Multi-Criteria Search**
```bash
curl -X GET \
  -u admin:password \
  "http://localhost:8092/bugs/search?title=login&status=OPEN&assignee=john&page=0&size=10"
```

**Paginated Results**
```bash
curl -X GET \
  -u admin:password \
  "http://localhost:8092/bugs/page?page=0&size=5&sort=title,asc"
```

**Custom Pagination (1-based indexing)**
```bash
curl -X GET \
  -u admin:password \
  "http://localhost:8092/bugs/changedefaultindex?pageNumber=2&size=5"
```

**Null-Safe Sorting**
```bash
curl -X GET \
  -u admin:password \
  "http://localhost:8092/bugs/sorted-nulls?page=0&size=10"
```

**Get Pagination Metadata**
```bash
curl -X GET \
  -u admin:password \
  "http://localhost:8092/bugs/metadata?page=0&size=10"
```

### 📊 Query Parameters

#### Pagination Parameters
| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| `page` | Integer | 0 | Page number (0-based) |
| `size` | Integer | 10 | Number of items per page |
| `sort` | String | - | Sort criteria (e.g., "title,asc") |

#### Search Parameters
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `title` | String | No | Filter by bug title (partial match) |
| `status` | String | No | Filter by exact status |
| `assignee` | String | No | Filter by exact assignee |

### 🔄 Response Formats

#### BugResponseDTO
```json
{
  "id": 1,
  "title": "Login Issue",
  "assignee": "john.doe",
  "status": "OPEN",
  "project": "ProjectA"
}
```

#### Paginated Response
```json
{
  "content": [
    {
      "id": 1,
      "title": "Login Issue",
      "assignee": "john.doe",
      "status": "OPEN",
      "project": "ProjectA"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10,
    "sort": {
      "sorted": true,
      "ascending": true
    }
  },
  "totalElements": 1,
  "totalPages": 1,
  "first": true,
  "last": true,
  "numberOfElements": 1
}
```

#### MetaData Response
```json
{
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 25,
  "totalPages": 3,
  "sortInfo": "title: ASC",
  "first": true,
  "last": false
}
```

## 🗄️ Database Configuration

### H2 In-Memory Database

The application uses H2 database for rapid development and testing:

#### Database Access
- **H2 Console URL**: `http://localhost:8092/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: *(empty)*
- **Driver Class**: `org.h2.Driver`

#### Database Schema

The application automatically creates the following table:

```sql
CREATE TABLE bug (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    title VARCHAR(255),
    assignee VARCHAR(255),
    status VARCHAR(255),
    project VARCHAR(255)
);
```

#### Sample Data Insertion

To test the application, you can insert sample data via H2 console:

```sql
INSERT INTO bug (title, assignee, status, project) VALUES 
('Login Authentication Issue', 'john.doe', 'OPEN', 'ProjectA'),
('Database Connection Error', 'jane.smith', 'IN_PROGRESS', 'ProjectB'),
('UI Layout Problem', 'bob.wilson', 'CLOSED', 'ProjectA'),
('Performance Issue', NULL, 'OPEN', 'ProjectC'),
('Security Vulnerability', 'alice.brown', NULL, 'ProjectB');
```

## ⚙️ Configuration

### Application Properties

Complete configuration in `src/main/resources/application.properties`:

```properties
# Application Configuration
spring.application.name=bugtrackersecuritybasicauth

# Server Configuration
server.port=8092

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA Configuration
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

# Security Configuration
spring.security.user.name=admin
spring.security.user.password=password
spring.security.user.roles=USER

# Pagination Configuration
spring.data.web.pageable.default-page-size=10
spring.data.web.pageable.page-parameter=page
spring.data.web.pageable.size-parameter=size
```

### Environment-Specific Configuration

For different environments, you can override properties:

#### Development (application-dev.properties)
```properties
spring.jpa.show-sql=true
logging.level.org.springframework.security=DEBUG
```

#### Production (application-prod.properties)
```properties
spring.jpa.show-sql=false
spring.h2.console.enabled=false
logging.level.root=WARN
```

### Security Configuration

The application uses Spring Security with the following configuration:

- **Authentication Type**: HTTP Basic Authentication
- **Default User**: admin/password
- **Security Headers**: Enabled
- **CSRF Protection**: Disabled for API endpoints

## 🏗️ Project Structure

```
bugtrackersecuritybasicauth/
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/com/example/bugtrackersecuritybasicauth/
│   │   │   ├── 📁 controller/
│   │   │   │   └── 📄 BugController.java              # REST API endpoints
│   │   │   ├── 📁 service/
│   │   │   │   └── 📄 BugService.java                 # Business logic layer
│   │   │   ├── 📁 repository/
│   │   │   │   └── 📄 BugRepository.java              # Data access layer
│   │   │   ├── 📁 entity/
│   │   │   │   └── 📄 Bug.java                        # JPA entity model
│   │   │   ├── 📁 dto/
│   │   │   │   ├── 📄 BugResponseDTO.java             # Response data transfer object
│   │   │   │   └── 📄 MetaData.java                   # Pagination metadata DTO
│   │   │   ├── 📄 SecurityConfig.java                 # Spring Security configuration
│   │   │   └── 📄 BugtrackersecuritybasicauthApplication.java  # Main application class
│   │   └── 📁 resources/
│   │       ├── 📄 application.properties             # Application configuration
│   │       ├── 📁 static/                            # Static web resources
│   │       └── 📁 templates/                         # Template files
│   └── 📁 test/
│       └── 📁 java/com/example/bugtrackersecuritybasicauth/
│           └── 📄 BugtrackersecuritybasicauthApplicationTests.java
├── 📁 target/                                         # Compiled classes and artifacts
├── 📄 pom.xml                                         # Maven configuration
├── 📄 README.md                                       # Project documentation
├── 📄 .gitignore                                      # Git ignore rules
└── 📄 mvnw, mvnw.cmd                                  # Maven wrapper scripts
```

### 📋 Component Descriptions

#### Controller Layer
- **BugController.java**: RESTful endpoints for bug management operations
  - Handles HTTP requests and responses
  - Input validation and parameter binding
  - Authentication integration

#### Service Layer
- **BugService.java**: Business logic implementation
  - Data transformation and validation
  - Complex filtering and search operations
  - Pagination and sorting logic

#### Repository Layer
- **BugRepository.java**: Data access abstraction
  - JPA repository interface
  - Custom query methods
  - Database interaction layer

#### Entity Layer
- **Bug.java**: JPA entity representing bug data
  - Database table mapping
  - Field definitions and constraints
  - Lombok annotations for boilerplate reduction

#### DTO Layer
- **BugResponseDTO.java**: API response data structure
- **MetaData.java**: Pagination information container

#### Configuration
- **SecurityConfig.java**: Spring Security setup
- **application.properties**: Application configuration

## 🔐 Security

### Authentication

The application implements HTTP Basic Authentication:

- **Method**: Basic Authentication
- **Encoding**: Base64
- **Credentials**: admin:password
- **Header**: `Authorization: Basic YWRtaW46cGFzc3dvcmQ=`

### Security Features

- ✅ **Endpoint Protection**: All API endpoints require authentication
- ✅ **Password Encoding**: Configurable password encoding
- ✅ **CORS Support**: Cross-origin resource sharing enabled
- ✅ **Security Headers**: Standard security headers included
- ✅ **Session Management**: Stateless session management

### Security Best Practices Implemented

1. **Input Validation**: Parameter validation and sanitization
2. **Error Handling**: Secure error responses without sensitive information
3. **Authentication Required**: No anonymous access to data
4. **Configurable Credentials**: Easy credential management

## 🧪 Testing

### Manual Testing

#### Using cURL
```bash
# Test authentication
curl -u admin:password http://localhost:8092/bugs/all

# Test pagination
curl -u admin:password "http://localhost:8092/bugs/page?page=0&size=3"

# Test search functionality
curl -u admin:password "http://localhost:8092/bugs/search?status=OPEN"
```

#### Using Postman

1. **Set Authentication**:
   - Type: Basic Auth
   - Username: `admin`
   - Password: `password`

2. **Import Collection**: Create requests for each endpoint

3. **Environment Variables**:
   ```json
   {
     "base_url": "http://localhost:8092",
     "username": "admin",
     "password": "password"
   }
   ```

### Automated Testing

```bash
# Run all tests
mvn test

# Run tests with coverage
mvn test jacoco:report

# Run integration tests
mvn verify
```

## 🚀 Deployment

### Local Deployment

```bash
# Build JAR file
mvn clean package

# Run JAR file
java -jar target/bugtrackersecuritybasicauth-0.0.1-SNAPSHOT.jar
```

### Docker Deployment

Create `Dockerfile`:
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/bugtrackersecuritybasicauth-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8092
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

Build and run:
```bash
docker build -t bug-tracker .
docker run -p 8092:8092 bug-tracker
```

### Production Considerations

- **Database**: Replace H2 with production database (PostgreSQL, MySQL)
- **Security**: Use environment variables for credentials
- **Logging**: Configure appropriate logging levels
- **Monitoring**: Add health checks and metrics
- **SSL/TLS**: Enable HTTPS in production

## 🤝 Contributing

### Development Setup

1. **Fork the repository**
2. **Create feature branch**: `git checkout -b feature/amazing-feature`
3. **Make changes and test**
4. **Commit changes**: `git commit -m 'Add amazing feature'`
5. **Push to branch**: `git push origin feature/amazing-feature`
6. **Open Pull Request**

### Code Style Guidelines

- Follow Java naming conventions
- Use Lombok annotations to reduce boilerplate
- Write comprehensive JavaDoc comments
- Maintain test coverage above 80%
- Follow REST API best practices

### Reporting Issues

When reporting issues, please include:
- Java version
- Maven version
- Operating system
- Steps to reproduce
- Expected vs actual behavior
- Error logs (if applicable)

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

**Educational Use**: This project is designed for learning purposes and demonstrates:
- Spring Boot application development
- RESTful API design
- Spring Security implementation
- JPA and database integration
- Pagination and sorting techniques

---

## Author

Lokeshwaran M

---
