# Venturis Setup Guide

Complete guide for setting up the Venturis development environment.

---

## Prerequisites

### Required Software

- **Node.js**: 18.x or higher ([Download](https://nodejs.org/))
- **Java**: JDK 17 or higher ([Download](https://adoptium.net/))
- **Maven**: 3.8+ (or use included Maven wrapper)
- **PostgreSQL**: 15+ ([Download](https://www.postgresql.org/download/))
- **Git**: Latest version

### Optional but Recommended

- **Docker & Docker Compose**: For containerized database
- **pgAdmin**: For database management GUI
- **Postman**: For API testing
- **VS Code** or **IntelliJ IDEA**: IDEs

---

## Quick Start with Docker

The fastest way to get started is using Docker Compose:

### 1. Clone the Repository

```bash
git clone <repository-url>
cd venturis
```

### 2. Start Database with Docker

```bash
cd docker
docker-compose up -d postgres
```

This will:
- Start PostgreSQL on port 5432
- Create the `venturis` database
- Run schema migrations
- Load seed data

### 3. Start Backend

```bash
cd backend
./mvnw spring-boot:run
```

Backend will be available at: http://localhost:8080

### 4. Start Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend will be available at: http://localhost:3000

---

## Manual Setup (Without Docker)

### 1. Database Setup

#### Create Database

```sql
-- Connect to PostgreSQL as superuser
psql -U postgres

-- Create database and user
CREATE DATABASE venturis;
CREATE USER venturis WITH PASSWORD 'venturis123';
GRANT ALL PRIVILEGES ON DATABASE venturis TO venturis;

-- Connect to the database
\c venturis

-- Run schema migration
\i database/migrations/001_create_schema.sql

-- Load seed data
\i database/seeds/002_seed_data.sql
```

#### Or using command line:

```bash
# Create database
createdb -U postgres venturis

# Run migrations
psql -U postgres -d venturis -f database/migrations/001_create_schema.sql

# Load seed data
psql -U postgres -d venturis -f database/seeds/002_seed_data.sql
```

### 2. Backend Setup

```bash
cd backend

# Configure database connection (if different from defaults)
# Edit src/main/resources/application.properties

# Install dependencies and run
./mvnw clean install
./mvnw spring-boot:run
```

#### Backend Configuration

Edit `backend/src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/venturis
spring.datasource.username=venturis
spring.datasource.password=venturis123

# Server
server.port=8080

# CORS (add your frontend URL)
venturis.cors.allowed-origins=http://localhost:3000,http://localhost:8080
```

### 3. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Configure environment variables
cp .env.example .env

# Edit .env file
# NUXT_PUBLIC_API_BASE=http://localhost:8080/api

# Run development server
npm run dev
```

---

## Verification

### 1. Check Backend is Running

Visit: http://localhost:8080/swagger-ui.html

You should see the Swagger API documentation.

### 2. Test Backend API

```bash
# Get all futures
curl http://localhost:8080/api/futures

# Should return JSON with futures data
```

### 3. Check Frontend is Running

Visit: http://localhost:3000

You should see the Venturis application with the map interface.

### 4. Check Database

```bash
# Connect to database
psql -U venturis -d venturis

# Check futures data
SELECT COUNT(*) FROM future_indices;
-- Should return 12

# Check news data
SELECT COUNT(*) FROM news_items;
-- Should return 5
```

---

## Development Workflow

### Backend Development

#### Run Tests

```bash
cd backend
./mvnw test
```

#### Build JAR

```bash
./mvnw clean package
```

#### Run with Profile

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

#### Hot Reload

Spring Boot DevTools is included for automatic restarts on code changes.

### Frontend Development

#### Development Server with Hot Reload

```bash
npm run dev
```

#### Type Checking

```bash
npm run typecheck
```

#### Linting

```bash
npm run lint
npm run lint:fix
```

#### Build for Production

```bash
npm run build
npm run preview
```

---

## IDE Setup

### IntelliJ IDEA (Backend)

1. **Import Project**: File → Open → Select `backend/pom.xml`
2. **Configure JDK**: File → Project Structure → Project SDK → 17
3. **Enable Lombok**: Install Lombok plugin and enable annotation processing
4. **Run Configuration**:
   - Main class: `com.venturis.VenturisApplication`
   - VM options: `-Dspring.profiles.active=dev`

### VS Code (Frontend)

#### Recommended Extensions

- Volar (Vue)
- TypeScript Vue Plugin
- Tailwind CSS IntelliSense
- ESLint
- Prettier

#### Settings

Create `.vscode/settings.json`:

```json
{
  "editor.codeActionsOnSave": {
    "source.fixAll.eslint": true
  },
  "editor.formatOnSave": true,
  "editor.defaultFormatter": "esbenp.prettier-vscode"
}
```

---

## Troubleshooting

### Backend Issues

#### Port 8080 Already in Use

```bash
# Find process using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>
```

#### Database Connection Refused

- Verify PostgreSQL is running: `pg_isready`
- Check PostgreSQL port: `psql -U postgres -c "SHOW port;"`
- Verify credentials in `application.properties`

#### Maven Build Fails

```bash
# Clear Maven cache
rm -rf ~/.m2/repository

# Clean and rebuild
./mvnw clean install -U
```

### Frontend Issues

#### Port 3000 Already in Use

Edit `nuxt.config.ts`:

```typescript
export default defineNuxtConfig({
  devServer: {
    port: 3001
  }
})
```

#### Module Not Found Errors

```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

#### Type Errors

```bash
# Regenerate Nuxt types
rm -rf .nuxt
npm run dev
```

### Database Issues

#### Schema Migration Fails

```bash
# Drop and recreate database
dropdb -U postgres venturis
createdb -U postgres venturis
psql -U postgres -d venturis -f database/migrations/001_create_schema.sql
```

#### Seed Data Errors

Make sure migrations are run before seeds:

```bash
psql -U venturis -d venturis -f database/migrations/001_create_schema.sql
psql -U venturis -d venturis -f database/seeds/002_seed_data.sql
```

---

## Next Steps

1. **Explore the API**: Visit http://localhost:8080/swagger-ui.html
2. **Review Documentation**: Check `/docs` folder for detailed guides
3. **Start Developing**: Pick a feature and start coding!
4. **Run Tests**: Ensure everything works before committing

---

## Additional Resources

- [Architecture Guide](./ARCHITECTURE.md)
- [API Documentation](./API.md)
- [Contributing Guidelines](../CONTRIBUTING.md) (if applicable)
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Nuxt 3 Docs](https://nuxt.com)
- [PostgreSQL Docs](https://www.postgresql.org/docs/)

---

## Getting Help

If you encounter issues:

1. Check this documentation
2. Review error logs
3. Search existing issues on GitHub
4. Create a new issue with:
   - Error message
   - Steps to reproduce
   - Environment details (OS, versions)
