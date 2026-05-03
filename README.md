# 🚌 Shuttle Booking API

A production-ready Spring Boot REST API for managing shuttle rides and bookings.

## Features
- Create and manage shuttle rides with routes
- Book rides with real-time seat availability tracking
- Cancel bookings with automatic seat restoration
- Global exception handling with proper HTTP status codes
- Dockerized for easy deployment

## Tech Stack
- Java 21
- Spring Boot 3.5
- PostgreSQL
- JPA / Hibernate
- Docker & Docker Compose

## API Endpoints

### Route
- `POST /createRoute` — Create a new route

### Ride
- `POST /createRide` — Create a new ride
- `GET /getRide/{id}` — Get ride by id
- `GET /getAllRides` — Get all rides
- `PUT /updateRide` — Update a ride
- `DELETE /deleteRide/{id}` — Delete a ride

### Booking
- `POST /bookRide` — Book a ride
- `GET /getAllBookings` — Get all bookings
- `GET /getBooking/{id}` — Get booking by id
- `DELETE /cancelBooking/{id}` — Cancel a booking

### User
- `POST /createUser` — Create a new user

## Running Locally

### With Docker
```bash
docker compose up --build
```

### Without Docker
1. Set up PostgreSQL and update `application.properties`
2. Run `mvn package`
3. Run `java -jar target/ShuttleBooking-0.0.1-SNAPSHOT.jar`

## Environment Variables
| Variable | Description |
|---|---|
| `SPRING_DATASOURCE_URL` | PostgreSQL connection URL |
| `SPRING_DATASOURCE_USERNAME` | Database username |
| `SPRING_DATASOURCE_PASSWORD` | Database password |