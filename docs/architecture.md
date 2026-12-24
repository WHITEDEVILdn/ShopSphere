# Architecture

```mermaid
flowchart LR
  B[Browser: HTML, CSS, JS] -->|JSON over REST| S[Spring Security]
  S --> C[Controller] --> V[Service] --> R[Repository] --> D[(MySQL)]
```

- Controller: reads requests and returns DTOs.
- Service: business rules and transactions.
- Repository: database access with Spring Data JPA.
- Entity: table mapping. DTO: data sent to or from the browser.

Frontend files live in `src/main/resources/static`, so pages and APIs share one origin.

## Folders (under src/main/java/com/shopsphere)
entity, repository, service, controller, dto, config, exception
