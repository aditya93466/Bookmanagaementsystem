# Book Management System (Spring Boot, In-Memory)

A minimal Spring Boot REST API to manage a collection of books with CRUD + filter/search, using a **static in-memory list** (no database).

## Requirements
- Java 17 or Java 21
- Maven 3.9 or more


## Run
```bash
mvn spring-boot:run
```
The app starts at `http://localhost:8080`.

## Endpoints

### 1) Add a new book
`POST /books`  
Body (JSON):
```json
{
  "title": "Domain-Driven Design",
  "author": "Eric Evans",
  "price": 650.0
}
```
Example (curl):
```bash
curl -X POST http://localhost:8080/books   -H "Content-Type: application/json"   -d '{"title":"Domain-Driven Design","author":"Eric Evans","price":650}'
```

### 2) Get all books
`GET /books`  
Example:
```bash
curl http://localhost:8080/books
```

### 3) Get a book by ID
`GET /books/{id}`  
Example:
```bash
curl http://localhost:8080/books/1
```

### 4) Update an existing book
`PUT /books/{id}`  
Body:
```json
{
  "title": "Clean Code (2nd Edition)",
  "author": "Robert C. Martin",
  "price": 500.0
}
```
Example:
```bash
curl -X PUT http://localhost:8080/books/1   -H "Content-Type: application/json"   -d '{"title":"Clean Code (2nd Edition)","author":"Robert C. Martin","price":500}'
```

### 5) Delete by ID
`DELETE /books/{id}`  
Example:
```bash
curl -X DELETE http://localhost:8080/books/1 -i
```

### 6) Search by author
`GET /books/search?author=xyz`  
Example:
```bash
curl "http://localhost:8080/books/search?author=martin"
```

### 7) Filter by price (cheaper than)
`GET /books/filter?price=500`  
Example:
```bash
curl "http://localhost:8080/books/filter?price=600"
```

## Notes
- Data is kept in memory only. Restarting the app resets the list.
- IDs are auto-generated if you don’t provide one in the POST body.
- Input is validated: title/author required, price must be non-negative.
- The service is thread-safe enough for demo purposes via `CopyOnWriteArrayList` and an `AtomicInteger` sequence.
- You can also use Postman: import the endpoints above; make sure to set `Content-Type: application/json` for POST/PUT.
