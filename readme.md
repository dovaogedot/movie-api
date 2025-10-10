# Movie database management REST API
Provides a RESTful API for managing a movie database. Includes endpoints for creating, retrieving, updating, and deleting movies, genres and actors.

## Project overview
The project is built using Spring Boot and JPA. It uses SQLite database for development purposes. The API follows the CRUD principles and provides pagination and sorting capabilities.


### Libraries used
- Spring Boot
    - Data Jpa
    - Web
    - Validation
- Lombok
- MapStruct

### Project structure
```hs
── controller             -- handling HTTP requests
   ├── BaseController        -- common basic requests (post, get, getAll, patch, delete)
   └── ...
── dto                    -- data transfer objects for POST, GET and PATCH methods
   ├── CollectionMutation    -- operations on collections in PATCH requests (see usage below)
   └── ...
── exception              -- custom exceptions
   └── ...
── exception_handler      -- handlers for both custom and built-in exceptions
   └── ...
── mapping                -- mapping classes between DTOs and entities
   ├── fetcher               -- for attaching entities to objects mapped from DTOs
   │   └── ...
   ├── impl                  -- mapper implementations using MapStruct
   ├── BaseMapper            -- base interface for mappers
   └── ...
── model                  -- entities representing the database schema
   ├── BaseEntity            -- base class for all entities
   └── ...
── repository             -- repositories for accessing data in the database
   ├── BaseRepository        -- base repository
   └── ...
── service                -- service layer providing business logic
   ├── BaseService           -- base service with common methods
   ├── impl                  -- service implementations
   └── ...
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
Unlike **Gradle**, requires **Maven** to be installed in your system.
```
mvn spring-boot:run
```
## Endpoints
### Common endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/{entity}`      | Creates a new entity |
| GET    | `/api/{entity}`      | Retrieves all entities |
| GET    | `/api/{entity}/{id}` | Retrieves an entity by ID |
| PATCH  | `/api/{entity}/{id}` | Updates an entity by ID (see specifics below) |
| DELETE | `/api/{entity}/{id}` | Deletes an entity by ID |

### Actor endpoint
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/actors?name={name}`   | Finds actors by name (exact match, case insensitive) |
| GET    | `/api/actors?search={text}` | Finds actors by name (partial match, case insensitive) |

### Movie endpoint
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/api/movies?genre={genreId}`      | Finds movies by genre |
| GET    | `/api/movies?year={releaseYear}`   | Finds movies by release year |
| GET    | `/api/movies?actor={actorId}`      | Finds movies by actor |
| GET    | `/api/movies/{id}/actors`          | Retrieves list of actors in movie |
| GET    | `/api/movies/search?title={title}` | Finds movies by title (partial match, case insensitive) |

## Payload examples
### Genre
```json
{
    "name": "Fantasy"          // not blank string
}
```

### Actor
```json
{
    "name": "Ryan Gosling",    // not blank string
    "birthDate": "1980-11-12"  // in YYYY-MM-DD format
}
```

### Movie
```json
{
    "title": "Drive",          // not blank string
    "releaseYear": 2011,       // positive integer
    "duration": 100            // positive integer (minutes)
}
```
