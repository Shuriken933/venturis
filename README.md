# 🌍 Venturis

*From Latin "venturus" → "what is to come"*

A predictive intelligence platform for global futures markets that combines real-time data, weather forecasts, production estimates, and machine learning to forecast market trends and display them on an interactive world map.

---

## 📋 Overview

Venturis is a full-stack web application that:
- **Scans** global futures markets (agricultural, energy, metals, etc.)
- **Analyzes** weather forecasts, production estimates, and investment data
- **Predicts** future price trends using machine learning
- **Visualizes** market intelligence on an interactive world map

---

## 🏗️ Architecture

```
venturis/
├── frontend/          # Nuxt 4 (Vue 3 + TypeScript + TailwindCSS)
├── backend/           # Spring Boot (Java 17+ REST API)
├── database/          # PostgreSQL schemas and migrations
│   ├── migrations/    # Database migration scripts
│   └── seeds/         # Seed data for development
├── docs/              # Technical documentation
└── docker/            # Docker configurations
```

---

## 🛠️ Tech Stack

### Frontend
- **Framework:** Nuxt 4 (Vue 3, TypeScript)
- **Styling:** TailwindCSS, Nuxt UI
- **Maps:** Leaflet / Mapbox GL JS
- **Charts:** Recharts / ECharts
- **State Management:** Pinia

### Backend
- **Framework:** Spring Boot 3.x
- **Language:** Java 17+
- **Database:** PostgreSQL 15+
- **ORM:** Spring Data JPA
- **Security:** Spring Security
- **Scheduler:** Spring Scheduler / Quartz

### Infrastructure
- **Containerization:** Docker & Docker Compose
- **Database:** PostgreSQL
- **Cache:** Redis (optional)
- **ML Service:** Python microservice (optional)

---

## 🚀 Quick Start

### Prerequisites
- Node.js 18+ & npm/yarn
- Java 17+
- PostgreSQL 15+
- Docker & Docker Compose (optional)

### Development Setup

#### 1. Clone the repository
```bash
git clone <repository-url>
cd venturis
```

#### 2. Start the database
```bash
cd docker
docker-compose up -d postgres
```

#### 3. Start the backend
```bash
cd backend
./mvnw spring-boot:run
```

#### 4. Start the frontend
```bash
cd frontend
npm install
npm run dev
```

#### 5. Access the application
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api
- API Documentation: http://localhost:8080/swagger-ui.html

---

## 📡 API Endpoints

### Futures Markets
- `GET /api/futures` - List all futures with base info
- `GET /api/futures/{id}` - Detailed future information
- `GET /api/futures/{id}/chart` - Historical price chart data

### Weather Data
- `GET /api/weather` - Current and forecasted weather data
- `GET /api/weather/zones/{zoneId}` - Weather for specific production zone

### News & Sentiment
- `GET /api/news` - Latest financial/commodity news
- `GET /api/news/{id}` - Detailed news article
- `GET /api/news/correlations/{futureId}` - News correlated to specific future

### Predictions
- `GET /api/predictions` - ML prediction results for all futures
- `GET /api/predictions/{futureId}` - Prediction for specific future

---

## 🎨 Features

### Interactive World Map
- Flat world map with production zone markers
- Color-coded indicators for market trends
- Click markers to view detailed analytics

### Real-Time Data Dashboard
- Live price updates
- Weather impact indicators
- News sentiment analysis
- Volatility rankings

### Predictive Analytics
- ML-powered price predictions
- Probability ranges and confidence intervals
- Historical accuracy metrics

### News Intelligence
- Curated news feed from multiple sources
- Correlation with market movements
- Sentiment analysis indicators

---

## 📚 Documentation

See the `/docs` directory for detailed documentation:
- [Architecture Guide](docs/ARCHITECTURE.md)
- [API Documentation](docs/API.md)
- [Frontend Guide](docs/FRONTEND.md)
- [Backend Guide](docs/BACKEND.md)
- [Deployment Guide](docs/DEPLOYMENT.md)

---

## 🤝 Contributing

1. Create a feature branch from `main`
2. Make your changes following the code style guide
3. Write tests for new features
4. Submit a pull request

---

## 📄 License

[Add your license here]

---

## 👥 Team

[Add team information here]

---

**Built with ❤️ for the future of market intelligence**
