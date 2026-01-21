# Travel Management Backend - Setup Guide

## Prerequisites

1. **Java 17** (already configured in your project)
2. **PostgreSQL** database server
3. **Maven** (using the included Maven wrapper)

## Database Setup

### Option 1: Using Existing PostgreSQL Installation

1. Start your PostgreSQL server

2. Create the database:
   ```sql
   CREATE DATABASE travel_db;
   ```

3. Update credentials in `src/main/resources/application.properties` if needed:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/travel_db
   spring.datasource.username=postgres
   spring.datasource.password=postgres
   ```

### Option 2: Using Docker (Recommended)

If you have Docker installed, run:

```bash
docker run --name travel-postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=travel_db -p 5432:5432 -d postgres:15
```

## Running the Application

### Step 1: Build the project

```bash
.\mvnw.cmd clean package
```

### Step 2: Run the application

```bash
.\mvnw.cmd spring-boot:run
```

The application will start on **http://localhost:8080**

Flyway will automatically:
- Enable the `pgcrypto` extension
- Create all tables (countries, currencies, places, journeys)
- Set up indexes and foreign keys

## Testing the APIs

### 1. Get all countries
```bash
curl http://localhost:8080/countries
```

### 2. Get all currencies
```bash
curl http://localhost:8080/currencies
```

### 3. Get places by country
```bash
curl "http://localhost:8080/places?countryId={country-uuid}"
```

### 4. Create a journey
```bash
curl -X POST http://localhost:8080/journeys \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Summer Vacation",
    "description": "Trip to Paris",
    "countryId": "{country-uuid}",
    "placeId": "{place-uuid}",
    "currencyId": "{currency-uuid}",
    "fromDate": "2026-07-01",
    "toDate": "2026-07-15",
    "amount": 5000,
    "durationDay": 14,
    "durationNight": 13,
    "status": "PLANNED"
  }'
```

### 5. Get all journeys
```bash
curl http://localhost:8080/journeys
```

### 6. Get journey by ID
```bash
curl http://localhost:8080/journeys/{journey-uuid}
```

### 7. Get journeys by country
```bash
curl "http://localhost:8080/journeys?countryId={country-uuid}"
```

### 8. Update a journey
```bash
curl -X PUT http://localhost:8080/journeys/{journey-uuid} \
  -H "Content-Type: application/json" \
  -d '{...}'
```

### 9. Delete a journey
```bash
curl -X DELETE http://localhost:8080/journeys/{journey-uuid}
```

## Inserting Sample Data

To test the APIs, you'll need some initial data. Connect to your PostgreSQL database and run:

```sql
-- Insert sample countries
INSERT INTO countries (code, name) VALUES ('FR', 'France');
INSERT INTO countries (code, name) VALUES ('US', 'United States');
INSERT INTO countries (code, name) VALUES ('JP', 'Japan');

-- Insert sample currencies
INSERT INTO currencies (code, name) VALUES ('EUR', 'Euro');
INSERT INTO currencies (code, name) VALUES ('USD', 'US Dollar');
INSERT INTO currencies (code, name) VALUES ('JPY', 'Japanese Yen');

-- Insert sample places (replace {country-uuid} with actual UUIDs from countries table)
INSERT INTO places (country_id, name) 
SELECT id, 'Paris' FROM countries WHERE code = 'FR';

INSERT INTO places (country_id, name) 
SELECT id, 'New York' FROM countries WHERE code = 'US';

INSERT INTO places (country_id, name) 
SELECT id, 'Tokyo' FROM countries WHERE code = 'JP';
```

## Troubleshooting

### Port 8080 already in use
Change the port in `application.properties`:
```properties
server.port=8081
```

### Database connection failed
- Verify PostgreSQL is running
- Check credentials in `application.properties`
- Ensure database `travel_db` exists

### Flyway migration failed
If you need to reset the database:
```sql
DROP DATABASE travel_db;
CREATE DATABASE travel_db;
```

Then restart the application.

## Project Structure

```
src/main/java/com/elca/bdp/
├── controller/      # REST API endpoints
├── service/         # Business logic
├── repository/      # Data access layer
├── entity/          # JPA entities
├── dto/             # Data transfer objects
├── mapper/          # Entity-DTO converters
└── exception/       # Error handling
```

## API Documentation

All endpoints return JSON responses. Error responses follow this format:

```json
{
  "timestamp": "2026-01-21T22:50:00",
  "status": 404,
  "error": "Not Found",
  "message": "Journey not found with id: 'xxx'",
  "details": []
}
```

Validation errors (400) include field-level details:

```json
{
  "timestamp": "2026-01-21T22:50:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid request parameters",
  "details": [
    "name: Name is required",
    "countryId: Country ID is required"
  ]
}
```
