<div align="center">

# 🚀 Spring Boot Loader Application

A Spring Boot web application for transaction loading and processing.

---

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" />
</p>

<p>
  <a href="#-features">Features</a> •
  <a href="#-tech-stack">Tech Stack</a> •
  <a href="#-getting-started">Quick Start</a> •
  <a href="#-api-endpoints">API Docs</a> •
  <a href="#-development">Development</a>
</p>

</div>

---

## ✨ Features

### 🔄 Transaction Processing
- **Data Loading**
  - Efficient loading of transaction data
  - Support for multiple data formats
  - Batch processing capabilities

- **Data Validation**
  - Input validation
  - Data integrity checks
  - Error handling and reporting

### 📊 Data Management
- **Storage**
  - Data persistence
  - Transaction management
  - Data retrieval and querying

- **Processing**
  - Batch operations
  - Asynchronous processing
  - Error recovery mechanisms

### 🛡️ Security
- **Authentication**
  - Secure API access
  - Role-based access control
  - JWT support

- **Audit**
  - Activity logging
  - Audit trails
  - Monitoring endpoints

---

## 🛠️ Tech Stack

### Core Components
| Component | Technology |
|-----------|------------|
| **Backend Framework** | Spring Boot 3.5.6 |
| **Java Version** | Java 21 |
| **Build Tool** | Apache Maven |
| **Testing** | JUnit 5, Mockito |
| **API Documentation** | Springdoc OpenAPI |

### Dependencies
| Dependency | Purpose |
|------------|---------|
| Spring Web | RESTful web services |
| Spring Data JPA | Database access |
| Spring Validation | Request validation |
| Spring Security | Authentication & Authorization |
| Lombok | Boilerplate reduction |
| Spring Boot Actuator | Application monitoring |
| H2 Database | In-memory database |
| Flyway | Database migration |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 21 or higher
- Maven 3.8.6 or later
- (Optional) Docker for containerized deployment

### Installation

1. **Clone the Repository**
   ```bash
   git clone [your-repository-url]
   cd loader
   ```

2. **Build the Application**
   ```bash
   mvn clean install
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**
   - API Documentation: `http://localhost:8080/swagger-ui.html`
   - Health Check: `http://localhost:8080/actuator/health`
   - Base URL: `http://localhost:8080/api`

---

## 📚 API Endpoints

### Transaction API
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| POST   | `/api/transactions/load` | Load new transactions | Required |
| GET    | `/api/transactions` | List all transactions | Required |
| GET    | `/api/transactions/{id}` | Get transaction by ID | Required |
| GET    | `/api/transactions/search` | Search transactions | Required |

### Batch Operations
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| POST   | `/api/batch/start` | Start a new batch job | Required |
| GET    | `/api/batch/status/{jobId}` | Get batch job status | Required |
| POST   | `/api/batch/stop/{jobId}` | Stop a running batch job | Required |

### Admin API
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| GET    | `/api/admin/metrics` | Application metrics | ADMIN role |
| GET    | `/api/admin/audit` | Audit logs | ADMIN role |
| POST   | `/api/admin/reprocess/{id}` | Reprocess failed transaction | ADMIN role |

---

## 🧪 Testing

### Running Tests
```bash
# Run all tests
mvn test

# Run integration tests
mvn test -Pintegration-test

# Run with coverage report
mvn clean test jacoco:report
```

### Test Coverage
- **Unit Tests**: Core business logic
- **Integration Tests**: API endpoints and database operations
- **Security Tests**: Authentication and authorization
- **Performance Tests**: Load testing with JMeter

---

## 🚀 Deployment

### Docker Deployment
```bash
# Build the application
mvn clean package -DskipTests

# Build the Docker image
docker build -t transaction-loader .

# Run the container
docker run -d -p 8080:8080 --name transaction-loader-app transaction-loader
```

### Environment Variables
```properties
# Server Configuration
SERVER_PORT=8080
SERVER_SERVLET_CONTEXT_PATH=/

# Database Configuration
SPRING_DATASOURCE_URL=jdbc:h2:mem:loaderdb
SPRING_DATASOURCE_USERNAME=sa
SPRING_DATASOURCE_PASSWORD=

# JPA/Hibernate
SPRING_JPA_HIBERNATE_DDL_AUTO=update
SPRING_JPA_SHOW_SQL=false

# Logging
LOGGING_LEVEL_ROOT=INFO
LOGGING_LEVEL_COM_TRANSACTION=DEBUG
```

---

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **Report Bugs**
   - Check existing issues before creating a new one
   - Provide detailed reproduction steps

2. **Suggest Enhancements**
   - Open an issue to discuss your ideas
   - Follow the project's coding standards

3. **Submit Pull Requests**
   - Fork the repository
   - Create a feature branch
   - Add tests for new functionality
   - Submit a pull request with a clear description

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 📧 Contact

Project Maintainer: [Your Name]  
Email: [your.email@example.com](mailto:your.email@example.com)  
GitHub: [@yourusername](https://github.com/yourusername)

---

## 🙏 Acknowledgments

- [Spring Boot](https://spring.io/projects/spring-boot)
- [H2 Database](https://www.h2database.com/)
- [Maven](https://maven.apache.org/)
- [JUnit 5](https://junit.org/junit5/)
- [Springdoc OpenAPI](https://springdoc.org/)

---

<div align="center">
  <p>Give a ⭐️ if this project helped you!</p>
</div>
