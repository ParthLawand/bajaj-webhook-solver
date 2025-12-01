# Bajaj Finserv Health - Webhook Application

A Spring Boot application developed for the Bajaj Finserv Health hiring challenge that demonstrates automated webhook processing and SQL problem-solving capabilities.

## 🚀 Features

- **Automatic Webhook Generation**: Sends POST request on application startup
- **Dynamic SQL Problem Solving**: Automatically selects and solves SQL questions based on registration number
- **JWT Authentication**: Secure API communication using JSON Web Tokens
- **RESTful API Integration**: Uses RestTemplate for HTTP communications
- **Error Handling**: Comprehensive error handling and logging

## 📋 Application Flow

1. **Startup**: Application automatically triggers webhook flow using `CommandLineRunner`
2. **Webhook Generation**: Sends POST request to generate webhook URL and access token
3. **SQL Solution**: Determines SQL question based on registration number (odd/even)
4. **Solution Submission**: Submits SQL query to webhook URL with JWT authentication

## 🛠️ Technology Stack

- **Java 17+**
- **Spring Boot 3.2.0**
- **Maven** for dependency management
- **RestTemplate** for HTTP client operations
- **Jackson** for JSON processing

## 📊 SQL Problems Implemented

### Question 1 (Odd Registration Numbers)
Finds the highest salary credited to an employee, excluding transactions made on the 1st day of any month.

### Question 2 (Even Registration Numbers)
Calculates the number of employees younger than each employee, grouped by department.

## 🚦 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Internet connection for API calls

## 💻 Quick Start

### 1. Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/bajaj-webhook-app.git
cd bajaj-webhook-app
```

### 2. Build the Application
```bash
mvn clean package
```

### 3. Run the Application
```bash
java -jar webhook-app-1.0.0.jar
```

**OR** run with Maven:
```bash
mvn spring-boot:run
```

## ⚙️ Configuration

Update your personal details in `src/main/java/com/bajajfinserv/service/WebhookService.java`:

```java
WebhookRequest request = new WebhookRequest(
    "Your Full Name",
    "Your Registration Number", 
    "your.email@example.com"
);
```

## 📝 Expected Output

When running successfully, you'll see:

```
Starting webhook flow...
Webhook generated successfully!
Solution submitted successfully!
Response: {"success":true,"message":"Webhook processed successfully"}
Webhook flow completed successfully!
SQL Query submitted: [Generated SQL Query]
```

## 🔧 Build Commands

### Development
```bash
# Compile only
mvn compile

# Run tests
mvn test

# Clean previous builds
mvn clean
```

### Production
```bash
# Create executable JAR
mvn clean package

# Run the JAR
java -jar target/webhook-app-1.0.0.jar
```

## 🌐 API Endpoints

The application interacts with:
- **Webhook Generation**: `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
- **Solution Submission**: `https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA`

## 📋 Dependencies

| Dependency | Purpose |
|------------|---------|
| spring-boot-starter-web | Web application support |
| spring-boot-starter-webflux | WebClient support |
| jackson-databind | JSON processing |

## 🐛 Troubleshooting

### Build Issues
- Ensure Java 17+ is installed: `java -version`
- Verify Maven installation: `mvn -version`
- Check internet connection for dependency downloads

### Runtime Issues
- Verify API endpoints are accessible
- Check registration details are properly configured
- Review console logs for specific error messages


## 👨‍💻 Developer Notes

- No controllers or REST endpoints - uses CommandLineRunner as specified
- JWT token automatically handled in Authorization header
- SQL query selection based on registration number modulo operation
- Comprehensive error handling for production reliability

## 📄 License

This project is developed for the Bajaj Finserv Health hiring challenge.

---

**Built with ❤️ for Bajaj Finserv Health Challenge**
