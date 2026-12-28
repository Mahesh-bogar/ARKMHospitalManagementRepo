# ARKM Hospital Backend

## Project structure
`com.arkm` follows the same package style as your ProductService:
- config
- controller
- dto
- entity
- exception
- repository
- request
- response
- service
- service/imp

## Run
1. Install JDK 17, Maven and MySQL 8.
2. Run `database/arkm_hospital_schema.sql` in MySQL Workbench.
3. Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD`.
4. Run the project as a Spring Boot application, or execute `mvn spring-boot:run`.

Backend URL: `http://localhost:8080`

## API endpoints
For each module, use:
- POST `/{module}/add`
- GET `/{module}/getAll`
- GET `/{module}/getById/{id}`
- PUT `/{module}/update/{id}`
- DELETE `/{module}/delete/{id}`

Modules: admin, department, doctor, patient, appointment, bill, prescription.

Example: `GET http://localhost:8080/patient/getAll`

## Important scope
This is a CRUD conversion starter matching the tables and package conventions of the uploaded projects. The old J2EE login/session/forgot-password workflows have not yet been converted into secure authentication endpoints. Add password hashing, authentication and role authorization before using real patient records or exposing this service.
