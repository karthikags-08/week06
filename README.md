# Blog Management REST API

A comprehensive RESTful API for blog management built with Spring Boot 3.x.

## 🚀 Features
- **RESTful Endpoints**: Full CRUD operations for Posts, Categories, and Comments.
- **Data Persistence**: JPA/Hibernate with H2 (Dev) and PostgreSQL (Prod support).
- **Validation**: Request validation using Jakarta Validation.
- **Error Handling**: Global exception handler for consistent responses.
- **Documentation**: Integrated Swagger/OpenAPI documentation.
- **Sample Data**: Automatically seeds initial data on startup.

## 🛠️ Technology Stack
- Java 17+ (Project uses 17, environment detected 24)
- Spring Boot 3.2.1
- Spring Data JPA
- H2 In-Memory Database
- Lombok
- Springdoc-OpenAPI (Swagger)

## 📂 Project Structure
```
week6-spring-blog-api/
│── src/main/java/com/blogapi/
│   ├── BlogApiApplication.java
│   ├── controller/      # API Controllers
│   ├── service/         # Business Logic
│   ├── repository/      # Data Access
│   ├── model/           # Entities & DTOs
│   ├── exception/       # Custom Exceptions & Handler
│   └── config/          # Configurations (Swagger, Data Seed)
└── src/main/resources/
    └── application.properties
```

## 🚦 How to Run
1. Ensure you have Java 17+ installed.
2. Run the application using your IDE or Maven:
   ```bash
   mvn spring-boot:run
   ```
3. Access the API:
   - **Base URL**: `http://localhost:8080/api`
   - **Swagger UI**: `http://localhost:8080/swagger-ui.html`
   - **H2 Console**: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:blogdb`, User: `sa`, Pass: `password`)

## 📝 API Endpoints

### Posts
- `GET /api/posts` - Get all posts (Paginated)
- `POST /api/posts` - Create new post
- `GET /api/posts/{id}` - Get post by ID
- `PUT /api/posts/{id}` - Update post
- `DELETE /api/posts/{id}` - Delete post

### Categories
- `GET /api/categories` - List categories
- `POST /api/categories` - Create category

### Comments
- `GET /api/posts/{postId}/comments` - List comments for a post
- `POST /api/posts/{postId}/comments` - Add a comment
