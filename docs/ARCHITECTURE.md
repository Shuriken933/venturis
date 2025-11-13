# Venturis Architecture Guide

## Overview

Venturis is a full-stack application built with a clean separation between frontend and backend, following modern best practices and architectural patterns.

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        Frontend (Nuxt 4)                    │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  │
│  │ MapView  │  │  Filters │  │   News   │  │  Charts  │  │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘  │
│       │             │              │             │         │
│       └─────────────┴──────────────┴─────────────┘         │
│                     │                                       │
│              ┌──────▼──────┐                               │
│              │  API Client  │                               │
│              │ (composables)│                               │
│              └──────┬───────┘                               │
└─────────────────────┼───────────────────────────────────────┘
                      │ REST/JSON
                      │
┌─────────────────────▼───────────────────────────────────────┐
│                Backend (Spring Boot)                        │
│  ┌──────────────────────────────────────────────────────┐  │
│  │                    Controllers                        │  │
│  │  /api/futures  /api/weather  /api/news  /api/pred   │  │
│  └────────────────────┬──────────────────────────────────┘  │
│                       │                                     │
│  ┌────────────────────▼──────────────────────────────────┐  │
│  │                    Services                           │  │
│  │  Business Logic, Validation, Data Processing         │  │
│  └────────────────────┬──────────────────────────────────┘  │
│                       │                                     │
│  ┌────────────────────▼──────────────────────────────────┐  │
│  │                  Repositories                         │  │
│  │  Data Access Layer (Spring Data JPA)                 │  │
│  └────────────────────┬──────────────────────────────────┘  │
└───────────────────────┼─────────────────────────────────────┘
                        │
┌───────────────────────▼─────────────────────────────────────┐
│                  PostgreSQL Database                        │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  │
│  │ Futures  │  │ Weather  │  │   News   │  │Predictions│  │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## Technology Stack

### Frontend

- **Framework**: Nuxt 4 (Vue 3 with TypeScript)
- **Styling**: TailwindCSS + Nuxt UI
- **State Management**: Pinia
- **Maps**: Leaflet.js
- **Charts**: ECharts
- **Build Tool**: Vite

### Backend

- **Framework**: Spring Boot 3.2
- **Language**: Java 17
- **Database**: PostgreSQL 15
- **ORM**: Spring Data JPA (Hibernate)
- **API Docs**: Springdoc OpenAPI (Swagger)
- **Build Tool**: Maven

## Data Flow

1. **User Interaction** → Frontend component emits event
2. **State Management** → Pinia store handles state updates
3. **API Call** → Composable makes HTTP request to backend
4. **Controller** → Validates request, calls service
5. **Service** → Contains business logic
6. **Repository** → Queries database via JPA
7. **Response** → Data flows back through layers
8. **UI Update** → Vue reactivity updates components

## Design Patterns

### Frontend

- **Composition API**: Vue 3 composition API for logic reuse
- **Composables**: Shared logic in composables/
- **Component-based**: Modular, reusable components
- **Type Safety**: TypeScript for compile-time checks

### Backend

- **Layered Architecture**: Controllers → Services → Repositories
- **Dependency Injection**: Spring's IoC container
- **Repository Pattern**: Spring Data JPA repositories
- **DTO Pattern**: ApiResponse wrapper for consistent responses
- **Builder Pattern**: Lombok @Builder for entity construction

## Security Considerations

### Current Implementation

- CORS configuration for allowed origins
- Input validation with Jakarta Validation
- SQL injection prevention via JPA/prepared statements

### Future Enhancements

- JWT authentication
- Role-based access control (RBAC)
- Rate limiting
- API key management
- HTTPS enforcement

## Scalability

### Horizontal Scaling

- Stateless backend (can run multiple instances)
- Database connection pooling
- Frontend served via CDN

### Performance Optimization

- Database indexing on frequently queried fields
- Pagination for large datasets
- Lazy loading in frontend
- Optional Redis caching layer

### Monitoring

- Spring Boot Actuator for health checks
- Logging with SLF4J
- Database query logging
- Performance metrics

## Directory Structure

```
venturis/
├── frontend/
│   ├── components/        # Vue components
│   ├── composables/       # Shared logic
│   ├── pages/             # Route pages
│   ├── stores/            # Pinia stores
│   ├── types/             # TypeScript types
│   └── assets/            # Static assets
│
├── backend/
│   └── src/main/java/com/venturis/
│       ├── controller/    # REST controllers
│       ├── service/       # Business logic
│       ├── repository/    # Data access
│       ├── model/         # Domain entities
│       ├── dto/           # Data transfer objects
│       └── config/        # Configuration
│
├── database/
│   ├── migrations/        # Schema DDL
│   └── seeds/             # Sample data
│
└── docker/                # Docker configs
```

## API Design Principles

- RESTful conventions
- JSON payloads
- Consistent response format (ApiResponse)
- HTTP status codes
- Pagination for collections
- Filtering via query parameters
- Clear endpoint naming

## Development Workflow

1. **Database First**: Define schema
2. **Backend Development**: Entities → Repositories → Services → Controllers
3. **API Testing**: Test endpoints with Swagger
4. **Frontend Development**: Types → API composables → Components
5. **Integration Testing**: End-to-end testing
6. **Deployment**: Docker containers

## Future Enhancements

### ML Integration

- Python microservice for predictions
- Model training pipeline
- Real-time price updates via WebSocket
- Historical data analysis

### Advanced Features

- Real-time notifications
- User personalization
- Export capabilities (PDF, Excel)
- Advanced charting with technical indicators
- Mobile app (React Native)

## Troubleshooting

### Common Issues

**Database Connection Failed**
- Check PostgreSQL is running
- Verify credentials in application.properties
- Ensure port 5432 is not blocked

**CORS Errors**
- Verify allowed origins in CorsConfig.java
- Check frontend API base URL

**Build Errors**
- Clear Maven cache: `mvn clean install`
- Clear npm cache: `rm -rf node_modules && npm install`

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Nuxt 3 Documentation](https://nuxt.com)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [TailwindCSS Documentation](https://tailwindcss.com)
