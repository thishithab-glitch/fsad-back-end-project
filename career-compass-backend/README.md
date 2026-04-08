# Career Compass Backend

This Spring Boot service turns the current React-only project into a full stack application.

## Suggested stack

- Backend: Spring Boot 3
- ORM: Spring Data JPA
- Local database: H2
- Production database: MySQL

## API summary

- `POST /api/auth/signup`
- `POST /api/auth/login`
- `GET /api/questions`
- `GET /api/careers`
- `POST /api/assessments/submit`
- `GET /api/assessments/latest/{userId}`
- `GET /api/admin/questions`
- `POST /api/admin/questions`
- `PUT /api/admin/questions/{id}`
- `DELETE /api/admin/questions/{id}`
- `GET /api/admin/careers`
- `POST /api/admin/careers`
- `PUT /api/admin/careers/{id}`
- `DELETE /api/admin/careers/{id}`

## Run locally

1. Install Java 17 and Maven.
2. Open a terminal in `backend/`.
3. Run `mvn spring-boot:run`.
4. The API will start at `http://localhost:8080`.
5. H2 console will be available at `http://localhost:8080/h2-console`.

## Frontend integration idea

- Replace `login()` in the React context with `POST /api/auth/login` or `POST /api/auth/signup`.
- Replace local `questions` and `careers` state initialization with `GET /api/questions` and `GET /api/careers`.
- Replace `saveAssessment()` with `POST /api/assessments/submit`.
- Replace admin local mutations with `/api/admin/*`.

## Notes

- This project currently uses CORS for `http://localhost:5173`.
- Authentication is intentionally simple so the structure stays easy to learn.
- For a production version, add JWT auth, role checks, and stronger admin protection.
