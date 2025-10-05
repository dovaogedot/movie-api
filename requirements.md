# Project Architecture

This is a robust REST API for managing a movie database using Spring Boot and JPA.
Source files are located in `src/main/java/com/dovaogedot/kmdb`

# Requirements

- Entities to represent movies, genres, and actors
- CRUD operations for each entity
- Endpoints to retrieve movies by genre or release year
- Functionality to associate actors with movies and vice versa
- Basic error handling and input validation

## Entities

- Genre (fields: id, name)
- Movie (fields: id, title, releaseYear, duration)
- Actor (fields: id, name, birthDate)

- Genre should have Many-to-Many relationship with Movie
- Movie should have Many-to-Many relationship with Actor
- Actor should have Many-to-Many relationship with Movie

## Additional instructions:

- id field will be the primary key for each entity and must be immutable once set
- birthDate should be in ISO 8601 date format (YYYY-MM-DD)

## Repository interface

- Create repository interfaces for each entity (GenreRepository, MovieRepository, ActorRepository)
- Extend JpaRepository for each interface to inherit basic CRUD operations

## Service layer

- Create GenreService, MovieService, and ActorService
- Implement CRUD methods for each service:

### Genre

- creating new genres
- retrieving all genres or a specific genre by ID
- fetching all movies in a specific genre
- modify an existing genre's name
- remove a genre from the database

### Movie

- adding new movies with their title, release year, duration, associated genre, and actors
- retrieve all movies
- fetch a specific movie by ID
- filter movies by genre or release year
- get all actors in a specific movie
- updating a movie's details (including its title, release year, duration, genre, and actors)
- removing a movie should also be supported

### Actor

- adding new actors with their name and birth date
- retrieve all actors
- get a specific actor by ID
- filter actors by name
- fetch all movies an actor has appeared in
- modify an existing actor's details (including their name, birth date, and associated movies)
- remove an actor from the database

### Recommendations

- use the PATCH method for updating entities instead of PUT

## Rest API controllers

- controller classes: GenreController, MovieController, and ActorController
- endpoints for each entity:
    - POST /api/{entity}: Create a new entity
    - GET /api/{entity}: Retrieve all entities
    - GET /api/{entity}/{id}: Retrieve a specific entity by ID
    - PATCH /api/{entity}/{id}: Partially update an existing entity
    - DELETE /api/{entity}/{id}: Delete an entity
- filtering endpoints for the following:
    - GET /api/movies?genre={genreId}: Retrieve movies filtered by genre
    - GET /api/movies?year={releaseYear}: Retrieve movies filtered by release year
    - GET /api/movies?actor={Actor.id}: Retrieve movies that the actor with the given id has starred in
    - GET /api/movies/{movieId}/actors: Retrieve all actors starring in a movie
    - GET /api/actors?name={name}: Retrieve actors filtered by name

## Basic error handling

- Input Validation: Bean Validation annotations (like @NotNull, @Size) on entity fields. @Valid annotation on controller methods to enforce these validations
- Custom Exceptions: ResourceNotFoundException to handle cases where requested data isn't found in the database
- Global Exception Handling: Global exception handler using @ControllerAdvice. This should catch and handle common exceptions, including custom ResourceNotFoundException and validation errors
- HTTP Status Codes and Error Messages: Return appropriate HTTP status codes (200 OK, 201 Created, 204 No Content, 404 Not Found, etc.). Provide clear, concise error messages that explain what went wrong.
