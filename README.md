# Server Monitoring System

## Prerequisites
- Java 17
- Maven
- MySQL Server

## Database Setup
1. Create a new MySQL database:
```sql
CREATE DATABASE server_monitoring_db;
```

2. Update `application.properties` with your MySQL credentials

## Running the Application
```bash
mvn clean install
mvn spring-boot:run
```

## API Documentation
Swagger UI: http://localhost:8080/swagger-ui.html

## Endpoints
- `POST /api/servers`: Create a new server
- `GET /api/servers`: List all servers
- `PUT /api/servers/{id}/rename`: Rename a server
- `GET /api/servers/{id}/status`: Get server status
- `POST /api/servers/{id}/start`: Start a server
- `POST /api/servers/{id}/stop`: Stop a server
- `DELETE /api/servers/{id}`: Delete a server