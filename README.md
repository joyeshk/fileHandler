# fileHandler
save large files over POST call

## API LIST
- `POST /saveLargeFile` - Upload a large file, limit 10GB. Limit and upload path configurable in `src/main/resources/application.properties`.
  - Request: Multipart form-data with file field named `file`.
  - Response: String message indicating success or failure.
  - curl:
    ```bash
    curl --location 'localhost:8080/saveLargeFile' --form 'file=@"/C:/Users/joyes/Downloads/AnyDesk.exe"'
    ```
- `/actuator/**` - Spring Boot Actuator endpoints for monitoring and management.
- `/info` - Application information endpoint.
## How to build and run image using Dockerfile
```bash
mvn clean package
docker build . -t joyeshk/filehandler:1.0
docker run -p 8080:8080 joyeshk/filehandler:1.0
```
