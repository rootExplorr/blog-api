# Blog API - Spring Boot Backend

A Spring Boot REST API for managing blog posts with persistent MySQL storage.

## Prerequisites

- **Java 11+** (JDK)
- **Maven 3.6+**
- **MySQL 8.0+** running locally

## Setup

### 1. Create MySQL Database

Open MySQL command line or your MySQL client and run:

```sql
CREATE DATABASE blog_db;
```

If you want to use different credentials, update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Build the Project

From the `blog-api` folder, run:

```bash
mvn clean install
```

This downloads dependencies and compiles the project.

### 3. Run the API

```bash
mvn spring-boot:run
```

Or build a JAR and run it:

```bash
mvn clean package
java -jar target/blog-api-0.0.1-SNAPSHOT.jar
```

The API will start on **http://localhost:8080**

## API Endpoints

All endpoints accept/return JSON.

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/blogs` | List all blogs |
| GET | `/api/blogs/{id}` | Get a single blog by ID |
| POST | `/api/blogs` | Create a new blog |
| PUT | `/api/blogs/{id}` | Update an existing blog |
| DELETE | `/api/blogs/{id}` | Delete a blog |

### Request/Response Format

**Create Blog (POST)**
```json
{
  "title": "My Blog Post",
  "author": "John Doe",
  "content": [
    {
      "type": "text",
      "data": "<p>Some <strong>bold</strong> text</p>",
      "caption": null,
      "alt": null
    },
    {
      "type": "image",
      "data": "data:image/png;base64,...",
      "caption": "My image",
      "alt": "Alternative text"
    }
  ]
}
```

**Response**
```json
{
  "id": 1,
  "title": "My Blog Post",
  "author": "John Doe",
  "contentJson": "[{\"type\":\"text\",\"data\":\"...\"}]",
  "createdAt": "2025-11-16T10:30:00Z"
}
```

## Database Schema

The API auto-creates the following tables:

- **blog** — stores blog posts (id, title, contentJson, author, createdAt)
- **content_block** — (if needed in future) for normalized content storage

## Connecting from Angular Frontend

Update the Angular service (`blog.service.ts`) to point to this API:

```typescript
private apiUrl = 'http://localhost:8080/api/blogs';

// Replace localStorage calls with HTTP calls to the API
```

Enable CORS if Angular is running on a different origin (already configured in `BlogController`).

## Troubleshooting

- **Connection refused:** Ensure MySQL is running (`mysql.server start` on Mac or check Services on Windows).
- **Database not found:** Run the CREATE DATABASE command above.
- **Maven not found:** Ensure Maven is installed and added to PATH. Verify with `mvn -v`.
- **Port 8080 in use:** Change `server.port` in `application.properties`.

## Next Steps

- Wire the Angular frontend to use the REST API instead of localStorage.
- Add image upload endpoint (`/api/blogs/{id}/upload-image`).
- Add search/filter endpoints.
- Implement authentication (Spring Security).
