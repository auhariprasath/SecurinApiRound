# Securin API Round

A Spring Boot application for managing recipes with JSON nutrient data storage.

## Features

- Recipe management with CRUD operations
- JSON nutrient data storage using custom converters
- RESTful API endpoints
- MySQL database integration

## Project Structure

- **Entity**: `RecipeEntity` - Main recipe entity with JSON nutrient field
- **DTO**: `NutrientsDTO` - Data Transfer Object for nutrients
- **Converter**: `NutrientsConverter` - JPA converter for JSON serialization/deserialization
- **Controller**: `RecipeController` - REST API endpoints
- **Service**: `RecipeService`, `dataService` - Business logic

## API Endpoints

### Base URL: `http://localhost:8080/recipes`

- **POST /recipes/load** - Load recipe data from JSON file
- **POST /recipes** - Create a new recipe
- **GET /recipes/top?limit={n}** - Get top recipes (default limit: 5)

## Recipe JSON Structure

```json
{
 "title": "Chocolate Cake",
 "cuisine": "Dessert",
 "prep_time": 20,
 "cook_time": 40,
 "description": "A rich chocolate cake...",
 "nutrients": {
 "calories": "500 kcal",
 "carbohydrateContent": "60 g",
 "proteinContent": "6 g",
 "fatContent": "25 g"
 },
 "serves": "6 servings"
}
```

## Database Schema

The `recipes` table includes a `nutrients` column with JSON column definition that stores nutrient data as JSON string.

## Technology Stack

- Java 21
- Spring Boot 4.0.3
- Spring Data JPA
- MySQL
- Lombok
- Jackson (JSON processing)
- Maven

## Setup and Run

1. Clone the repository
2. Configure MySQL database in `application.properties`
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## JSON Converter Implementation

The application uses a custom JPA converter (`NutrientsConverter`) to handle the automatic conversion between:
- **Postman/API**: Nested JSON object for nutrients
- **Database**: JSON string stored in nutrients column

This allows seamless API interaction while maintaining efficient database storage.
