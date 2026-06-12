# Hotel Reservation System

A simple Spring Boot web application for managing hotel rooms, clients, and reservations. The project provides a minimal CRUD backend and a Thymeleaf-based UI for viewing rooms, clients, and reservations and creating new bookings.

## Features

- View available rooms and room details
- Manage clients (list/add/edit)
- Create and view reservations
- Simple server-rendered UI using Thymeleaf

## Tech Stack

- Java + Spring Boot
- Maven (wrapper included)
- Thymeleaf templates for server-side pages
- Plain CSS/JS for basic client-side behavior

## Project Structure (high level)

- `src/main/java/com/hotel/controller` - Spring MVC controllers
- `src/main/java/com/hotel/service` - Business logic services
- `src/main/java/com/hotel/dao` - Spring Data repositories
- `src/main/java/com/hotel/entity` - JPA entities: `Chambre`, `Client`, `Reservation`
- `src/main/java/com/hotel/dto` - Data transfer objects
- `src/main/resources/templates` - Thymeleaf HTML templates
- `src/main/resources/static` - Static assets (CSS, JS)

Pages included in the UI:

- `/` - Home page
- `/chambres` - Rooms list
- `/clients` - Clients list
- `/reservations` - Reservations list
- `/reserver` - Reservation creation page

These endpoints are implemented by the controllers in `com.hotel.controller`.

## Running the application

On Windows (recommended):

```powershell
mvnw.cmd spring-boot:run
```

On Unix/macOS:

```bash
./mvnw spring-boot:run
```

Alternatively, build the jar then run:

```bash
./mvnw package
java -jar target/*.jar
```

Application settings (database, ports, etc.) can be adjusted in `src/main/resources/application.properties`.

## Notes for developers

- The app uses a repository/service/controller pattern. Add validation and error handling as needed.
- Tests are located under `src/test/java`.
- To change the UI, edit Thymeleaf templates under `src/main/resources/templates`.

## License

This project does not include a license file. Add one if you intend to publish or share the code.
