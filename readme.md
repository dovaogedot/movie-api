# Movie database management REST API
Provides a **RESTful API** for managing a movie database. Includes endpoints for creating, retrieving, updating, and deleting **movies**, **genres** and **actors**.


## Project overview
The project is built using **Spring Boot**. It uses **SQLite** database for development purposes. I tried to be as **SOLID** as possible but sacrifices had to be made. The API follows the **CRUD** principles and provides pagination and sorting capabilities.


### Libraries used
- [Spring Boot](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot)
    - [Data Jpa](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-data-jpa)
    - [Web](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-web)
    - [Validation](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-validation)
    - [Security](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-security)
- [Lombok](https://mvnrepository.com/artifact/org.projectlombok/lombok)
- [MapStruct](https://mvnrepository.com/artifact/org.mapstruct/mapstruct)
- [SpringDoc OpenAPI](https://mvnrepository.com/artifact/org.springdoc/springdoc-openapi-starter-webmvc-ui)


### Features
- Swagger UI (`/swagger-ui/index.html`)
- Basic authentication
- Rate limiting


### Structure
```hs
── src/main/java/com/dovaogedot/kmdb
   ├── configuration          -- configuration classes
   │   ├── auth               -- basic authentication configuration
   │   │   └── ...
   │   ├── rate_limiter       -- rate limiter configuration
   │   │   └── ...
   │   └── ...
   ├── controller             -- handling HTTP requests
   │   └── ...
   ├── dto                    -- data transfer objects for POST, GET and PATCH methods
   │   └── ...
   ├── exception              -- custom exceptions
   │   └── ...
   ├── exception_handler      -- handlers for both custom and built-in exceptions
   │   └── ...
   ├── mapping                -- mapping classes between DTOs and entities
   │   ├── fetcher               -- for attaching entities to objects mapped from DTOs
   │   │   └── ...
   │   └── ...
   ├── model                  -- entities representing the database schema
   │   └── ...
   ├── repository             -- repositories for accessing data in the database
   │   └── ...
   └── service                -- service layer providing business logic
       └── ...
── src/main/test/java/com/dovaogedot/kmdb
   ├── Postman.json           -- postman collection for API testing in Postman
   └── ...                    -- .http files for API testing in VSCode REST Client
```


## Requirements
- Java 21+


## Build and run
Project supports both **Gradle** and **Maven** build systems. Choose the one you prefer:<br>


### Gradle
```bash
./gradlew bootRun
```


### Maven
Requires **Maven** to be installed in your system. Grab it [here](https://maven.apache.org/install.html).
```
mvn spring-boot:run
```


## Endpoints

### Common
| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST**   | `/api/{entity}`      | Creates a new entity      |
| **GET**    | `/api/{entity}`      | Retrieves all entities    |
| **GET**    | `/api/{entity}/{id}` | Retrieves an entity by ID |
| **PATCH**  | `/api/{entity}/{id}` | Updates an entity by ID   |
| **DELETE** | `/api/{entity}/{id}` | Deletes an entity by ID   |


### Genre
| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET**    | `/api/genres?name={name}`   | Finds genres by name (exact match, case insensitive)   |


### Actor
| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET**    | `/api/actors?name={name}`   | Finds actors by name (exact match, case insensitive)   |
| **GET**    | `/api/actors?search={text}` | Finds actors by name (partial match, case insensitive) |


### Movie
| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET**    | `/api/movies?genre={genreId}`      | Finds movies by genre             |
| **GET**    | `/api/movies?year={releaseYear}`   | Finds movies by release year      |
| **GET**    | `/api/movies?actor={actorId}`      | Finds movies by actor             |
| **GET**    | `/api/movies/{id}/actors`          | Retrieves list of actors in movie |
| **GET**    | `/api/movies/search?title={title}` | Finds movies by title (partial match, case insensitive) |


### Fill
| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST**    | `/api/fill` | Creates a bunch of actors, genres, movies and associates them |
| **DELETE**  | `/api/fill` | Deletes everything                                            |


## Permissions
| Auth | Method | Endpoint |
| ---- | ------ | -------- |
| Unauthenticated | `GET` | all                    |
| `User`          | all   | all except `/api/fill` |
| `Admin`         | all   | all                    |


## Payload examples
Example requests can also be seen on **Swagger API Docs** at `/swagger-ui/index.html`


### Genre
```json
{
    "name": "Fantasy"          // non blank string
}
```


### Actor
```json
{
    "name": "Ryan Gosling",    // non blank string
    "birthDate": "1980-11-12"  // in YYYY-MM-DD format
}
```


### Movie
```json
{
    "title": "Drive",          // non blank string
    "releaseYear": 2011,       // positive integer
    "duration": 100,           // positive integer (minutes)
    "genres": [1, 3, 5],       // IDs of genres
    "actors": [2, 4, 6]        // IDs of actors
}
```


## Updating Movie
Movie has 2 related entities that can be updated: `Genres` and `Actors`. Updating a relation consists of series of operations: `clear`, `add`, `remove`, `xor`. Each operation has `op` field and `ids` array (except `clear`). Operations are applied in order.

Example `PATCH /api/movies/1`:
```json
{
    "title": "Interstellar 2",
    "genres": [
        { "op": "clear" },                  // removes all
        { "op": "add", "ids": [5, 6, 7] },  // adds 5, 6, 7
        { "op": "clear" },                  // removes all
        { "op": "add", "ids": [1, 2, 3] },  // adds 1, 2, 3
        { "op": "remove", "ids": [3] },     // removes 3
        { "op": "xor", "ids": [2] }         // removes all except 2
    ]
}
```