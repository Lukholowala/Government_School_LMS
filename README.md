# Government_School_LMS

Plain Java school LMS scaffold with:

- a JDK `HttpServer` backend
- MongoDB persistence through the MongoDB Java driver
- a React frontend in `frontend/`

## Structure

- `src/main/java/com/governmentschool/lms` - backend entrypoint and packages
- `src/main/java/com/governmentschool/lms/infra` - HTTP server and MongoDB wiring
- `src/main/java/com/governmentschool/lms/service` - application services
- `src/main/java/com/governmentschool/lms/repository` - MongoDB access helpers
- `src/main/java/com/governmentschool/lms/portal` - dashboard view models
- `frontend/` - React UI

## Run backend

Set:

- `MONGODB_URI` default `mongodb://localhost:27017`
- `MONGODB_DB` default `schools_lms`
- `HTTP_PORT` default `8080`

Then run:

```bash
mvn test
```

To start the backend after building:

```bash
mvn -q -DskipTests exec:java
```

## Run frontend

From `frontend/`:

```bash
npm install
npm run dev
```

## Notes

The current codebase is organized so the student dashboard, curriculum browser, assessments, analytics, support, and admin views can evolve without introducing a framework dependency like Spring Boot.
