# Book API
 
A Spring Boot REST API for managing books. You can add a book, delete a book and add several books by uploading a JSON file.
 
## Tech stack
 
- Java 21 or later
- Spring Boot 4.2.1 (Web MVC, Data JPA)
- H2 in-memory database
- Maven
 
## Running the project
 
1. In IntelliJ IDEA, choose **File > Open**, select `pom.xml` and open it as a project.
2. Wait for Maven to download the dependencies.
3. Run `BookApiApplication`.
 
The API starts at `http://localhost:8080/api/books`.
 
## Book attributes
 
| Field | Type | Notes |
|---|---|---|
| `id` | String | Unique key, required |
| `author` | String | |
| `title` | String | |
| `genre` | String | |
| `price` | Decimal | |
| `publish_date` | Date | Format `YYYY-MM-DD` |
| `description` | String | Up to 1000 characters |
 
## Endpoints
 
| Method | Path | Purpose | Responses |
|---|---|---|---|
| GET | `/api/books` | List all books | 200 |
| POST | `/api/books` | Add one book | 201, 400 (missing id), 409 (duplicate id) |
| DELETE | `/api/books/{id}` | Delete a book | 204, 404 (not found) |
| POST | `/api/books/upload` | Add books from a JSON file (form field `file`) | 200, 400 (invalid file) |
 
## Examples
 
Run these from the project folder. In Windows PowerShell, type `curl.exe` instead of `curl`.
 
Upload the sample file:
 
```
curl -F "file=@sample.json" http://localhost:8080/api/books/upload
```
 
On an empty database, the response lists `bk101` and `bk102` under `added`. Ids that already exist are listed under `skipped`.
 
List and delete:
 
```
curl http://localhost:8080/api/books
curl -X DELETE http://localhost:8080/api/books/bk101
```
 
To add one book, send a `POST` to `/api/books` (in Postman: Body > raw > JSON):
 
```json
{
  "id": "bk103",
  "author": "Corets, Eva",
  "title": "Maeve Ascendant",
  "genre": "Fantasy",
  "price": 5.95,
  "publish_date": "2026-11-17",
  "description": "A young woman leads a rebuilding society."
}
```
 
## Upload file format
 
See `sample.json`. Books are read from the list at `catalog.book`.
 
## Project structure
 
| File | Role |
|---|---|
| `BookApiApplication.java` | Starts the application |
| `Book.java` | Entity (database table) |
| `BookRepository.java` | Database operations |
| `CatalogFile.java` | Shape of the upload file |
| `BookController.java` | REST endpoints |
| `application.properties` | Database settings |
 
## Limitations
 
- Data is lost when the application stops.
- Only `id` is validated.
- There are no automated tests or authentication.
 
