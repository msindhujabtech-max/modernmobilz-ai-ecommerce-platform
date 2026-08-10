# AI E-Commerce Platform

> **AI-Powered E-Commerce System with Semantic Search, Recommendations, and Intelligent Analytics**
> 
> Production-grade platform built with FastAPI, React, PostgreSQL, pgvector, and AI/LLM integration.

---

## 📋 Project Overview

This is an **AI-driven e-commerce platform** designed to provide an intelligent shopping experience through:

- 🔍 **Semantic Product Search** - AI-powered search using embeddings
- ⭐ **Smart Recommendations** - Personalized product suggestions
- 💬 **Natural Language Interface** - Chat-based order assistance
- 📊 **AI Analytics** - Business intelligence and reporting
- 🤖 **Multi-Agent System** - Specialized AI agents for different tasks
- 🔐 **Enterprise Security** - JWT authentication, role-based access
- 📈 **Scalable Architecture** - Docker, Kubernetes-ready

---

## 🎯 Key Features (Planned)

- **Product Discovery**
  - Full-text and semantic search
  - AI-powered product recommendations
  - Product comparison
  - Advanced filtering and sorting

- **Order Management**
  - Intelligent order assistance
  - Real-time inventory tracking
  - Automated order confirmation
  - Order history and tracking

- **AI Capabilities**
  - RAG (Retrieval Augmented Generation) for product knowledge
  - Natural language to SQL for analytics
  - Review sentiment analysis
  - Automated report generation
  - Customer service chatbot

- **Admin Features**
  - Product and inventory management
  - Order and payment processing
  - Sales analytics dashboards
  - Promotion management

---

## 🏗️ Architecture Overview

```
┌─────────────┐         ┌──────────────┐         ┌──────────────┐
│   React     │◄──────►│   FastAPI    │◄──────►│     AI       │
│  Frontend   │         │   Gateway    │         │ Orchestrator │
└─────────────┘         └──────────────┘         └──────────────┘
                               ▲                        ▲
                               │                        │
                ┌──────────────┴───────────────────────┴──────────────┐
                │                                                     │
         ┌──────▼────────┐         ┌──────────────┐         ┌────────▼────┐
         │ PostgreSQL    │         │   Redis      │         │     LLM     │
         │  + pgvector   │         │   Cache      │         │   (OpenAI)  │
         └───────────────┘         └──────────────┘         └─────────────┘
```

**See [ARCHITECTURE.md](docs/ARCHITECTURE.md) for detailed diagrams and specifications.**

---

## 🚀 Quick Start

### Prerequisites

- Python 3.12+
- Node.js 18+
- Docker & Docker Compose
- PostgreSQL 15+ (or use Docker)
- Redis 7+ (or use Docker)
- Git

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/ai-ecommerce-platform.git
cd ai-ecommerce-platform
```

### 2. Setup Environment

```bash
# Copy environment template
cp .env.example .env

# Update .env with your local settings
# (Use default values for local development)
```

### 3. Start Development Environment

```bash
# Using docker-compose (recommended)
docker-compose up -d

# Or using make command
make dev
```

### 4. Initialize Database

```bash
cd backend
python -m alembic upgrade head
python scripts/seed_data.py
```

### 5. Install Dependencies

```bash
# Backend
cd backend
pip install -r requirements.txt

# Frontend
cd frontend
npm install
```

### 6. Start Services

```bash
# Terminal 1 - Backend API
cd backend
uvicorn app.main:app --reload

# Terminal 2 - Frontend (new terminal)
cd frontend
npm run dev
```

### 7. Access Application

- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8000
- **API Docs**: http://localhost:8000/docs
- **pgAdmin** (if using Docker): http://localhost:5050

---

## 📦 Tech Stack

### Backend
- **Framework**: FastAPI (Python 3.12)
- **ORM**: SQLAlchemy 2.0
- **Validation**: Pydantic v2
- **Database**: PostgreSQL 15+
- **Vector DB**: pgvector extension
- **Cache**: Redis 7+
- **Async**: AsyncIO, Uvicorn
- **AI/LLM**: LangGraph, OpenAI API

### Frontend
- **Framework**: React 18 + TypeScript
- **Build Tool**: Vite
- **State Management**: Redux Toolkit
- **Styling**: Tailwind CSS
- **HTTP Client**: Axios
- **UI Components**: Headless UI

### DevOps
- **Containerization**: Docker, Docker Compose
- **CI/CD**: GitHub Actions
- **Cloud**: AWS / Azure (deployment ready)
- **Monitoring**: Sentry (optional)

---

## 📁 Project Structure

```
ai-ecommerce-platform/
├── backend/              # FastAPI backend
│   ├── app/
│   │   ├── ai/          # AI agents and orchestration
│   │   ├── api/         # REST endpoints
│   │   ├── models/      # SQLAlchemy models
│   │   ├── services/    # Business logic
│   │   ├── db/          # Database and migrations
│   │   └── main.py
│   ├── tests/
│   └── requirements.txt
├── frontend/             # React frontend
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── App.tsx
│   └── package.json
├── database/             # DB scripts and migrations
├── docs/                 # Documentation
├── docker-compose.yml    # Local dev environment
├── .github/workflows/    # CI/CD
└── README.md (this file)
```

---

## 🔧 Development

### Common Commands

```bash
# Setup project
make setup

# Start development environment
make dev

# Run tests
make test
make test-backend
make test-frontend

# Code quality
make lint
make format

# Database migrations
make migrate
make seed

# View logs
make logs

# Stop services
make stop
```

### Git Workflow

1. **Create Feature Branch**
   ```bash
   git checkout -b feature/your-feature develop
   ```

2. **Commit with Conventional Commits**
   ```bash
   git commit -m "feat(search): add semantic product search"
   git commit -m "fix(order): handle payment errors"
   git commit -m "test(auth): add JWT validation tests"
   ```

3. **Push and Create PR**
   ```bash
   git push origin feature/your-feature
   # Create PR on GitHub → develop branch
   ```

4. **After Merge**
   - Delete feature branch
   - Close related GitHub issues

**See [CONTRIBUTING.md](docs/CONTRIBUTING.md) for detailed guidelines.**

---

## 📚 Documentation

- [**ARCHITECTURE.md**](docs/ARCHITECTURE.md) - System and AI architecture
- [**DEVELOPMENT.md**](docs/DEVELOPMENT.md) - Developer setup guide
- [**CONTRIBUTING.md**](docs/CONTRIBUTING.md) - Contribution guidelines
- [**API.md**](docs/API.md) - API documentation
- [**DATABASE.md**](docs/DATABASE.md) - Database schema
- [**DEPLOYMENT.md**](docs/DEPLOYMENT.md) - Deployment guide

---

## 🤖 AI Architecture

The platform uses a **multi-agent AI system** with the following components:

### AI Agents

| Agent | Purpose | Example |
|-------|---------|---------|
| **Search Agent** | Full-text & semantic search | "Find wireless headphones under $100" |
| **Recommendation Agent** | Personalized suggestions | Upsell, cross-sell, trending |
| **RAG Agent** | Knowledge retrieval | Product specifications, FAQs |
| **Order Agent** | Order assistance | Order creation, status inquiries |
| **Analytics Agent** | Business intelligence | Sales reports, customer insights |
| **Inventory Agent** | Stock management | Availability, reorder alerts |
| **Review Agent** | Sentiment analysis | Review analysis, quality assessment |

### LLM Integration

- **Provider**: OpenAI (configurable)
- **Models**:
  - `gpt-4` for complex reasoning
  - `text-embedding-3-small` for embeddings
- **Vector Database**: pgvector (1536-dimensional embeddings)
- **Caching**: Redis for performance

---

## 🔐 Security

- **Authentication**: JWT with refresh tokens
- **Authorization**: Role-based access control (RBAC)
- **Password Security**: bcrypt hashing
- **CORS**: Configured for specific origins
- **SQL Injection**: Protected via SQLAlchemy ORM
- **Rate Limiting**: Redis-based rate limiter
- **Environment Secrets**: GitHub Secrets for production

**See [SECURITY.md](docs/SECURITY.md) for detailed security practices.**

---

## 📊 Milestones & Roadmap

- **Phase 1** ✅ - Architecture & GitHub Setup (Current)
- **Phase 2** - Backend APIs & Database
- **Phase 3** - AI Integration & Agents
- **Phase 4** - Frontend Development
- **Phase 5** - Testing & Deployment

**Full roadmap in [ARCHITECTURE.md](docs/ARCHITECTURE.md#github-issues--milestones)**

---

## 🧪 Testing

### Backend Testing
```bash
# All tests
cd backend
pytest

# With coverage
pytest --cov=app

# Specific test
pytest tests/unit/test_services.py
```

### Frontend Testing
```bash
# All tests
cd frontend
npm run test

# With coverage
npm run test -- --coverage

# Watch mode
npm run test -- --watch
```

### CI/CD
GitHub Actions automatically runs tests on:
- Every push to `develop` or `main`
- Every pull request to `develop` or `main`
- Manual trigger via GitHub Actions UI

---

## 🐳 Docker

### Build Images
```bash
docker-compose build
```

### Run Services
```bash
docker-compose up
```

### View Logs
```bash
docker-compose logs -f backend
docker-compose logs -f frontend
```

### Stop Services
```bash
docker-compose down
```

---

## ☁️ Deployment

### AWS Deployment
- RDS for PostgreSQL
- ElastiCache for Redis
- EC2/ECS for backend
- CloudFront for frontend
- S3 for assets

### Azure Deployment
- Azure Database for PostgreSQL
- Azure Cache for Redis
- App Service for backend
- Static Web Apps for frontend

**See [DEPLOYMENT.md](docs/DEPLOYMENT.md) for step-by-step guide.**

---

## 📞 Support & Contact

- **Issues**: [GitHub Issues](https://github.com/yourusername/ai-ecommerce-platform/issues)
- **Discussions**: [GitHub Discussions](https://github.com/yourusername/ai-ecommerce-platform/discussions)
- **Email**: support@example.com

---

## 📄 License

This project is licensed under the MIT License - see [LICENSE](LICENSE) for details.

---

## 👥 Contributing

We welcome contributions! Please see [CONTRIBUTING.md](docs/CONTRIBUTING.md) for guidelines.

**Steps:**
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

---

## 🎓 Learning Resources

- [FastAPI Documentation](https://fastapi.tiangolo.com/)
- [SQLAlchemy Guide](https://docs.sqlalchemy.org/)
- [React Documentation](https://react.dev)
- [pgvector Guide](https://github.com/pgvector/pgvector)
- [LangGraph Documentation](https://langchain-ai.github.io/langgraph/)

---

**Last Updated**: August 2026  
**Status**: 🚀 Phase 1 - Architecture Complete

