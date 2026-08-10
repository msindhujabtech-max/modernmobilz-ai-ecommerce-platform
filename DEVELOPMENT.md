# Development Guide - AI E-Commerce Platform

Complete guide for setting up development environment and building features.

---

## 📋 Prerequisites

### System Requirements
- **OS**: macOS, Linux, or Windows (WSL2)
- **Python**: 3.12+
- **Node.js**: 18+
- **Docker**: 24.0+
- **Docker Compose**: 2.20+
- **Git**: 2.40+
- **RAM**: 8GB minimum (16GB recommended)

### Required Software

```bash
# Install Python 3.12
# macOS:
brew install python@3.12

# Ubuntu/Debian:
sudo apt update && sudo apt install python3.12 python3.12-venv python3.12-dev

# Windows: Download from python.org
```

```bash
# Install Node.js 18+
# macOS:
brew install node@18

# Ubuntu/Debian:
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt-get install -y nodejs

# Windows: Download from nodejs.org
```

```bash
# Install Docker
# macOS/Windows: Download Docker Desktop
# Ubuntu/Debian:
curl -fsSL https://get.docker.com -o get-docker.sh
sudo sh get-docker.sh
```

---

## 🚀 Initial Setup

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/ai-ecommerce-platform.git
cd ai-ecommerce-platform
```

### 2. Setup Environment Variables

```bash
# Copy environment template
cp .env.example .env

# Edit .env with your settings
# (defaults work for local development)
```

### 3. Create Python Virtual Environment

```bash
# Backend
cd backend
python3.12 -m venv venv

# Activate venv
# macOS/Linux:
source venv/bin/activate

# Windows:
venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt
pip install -r requirements-dev.txt  # Development dependencies
```

### 4. Setup Frontend

```bash
cd frontend
npm install
```

### 5. Start Development Environment

**Option A: Using Docker Compose (Recommended)**

```bash
# Start all services
docker-compose up -d

# Check status
docker-compose ps

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

Access:
- PostgreSQL: `localhost:5432`
- Redis: `localhost:6379`
- pgAdmin: `http://localhost:5050`

**Option B: Local Setup**

```bash
# Terminal 1 - PostgreSQL
docker run -d \
  --name ecommerce-postgres \
  -e POSTGRES_USER=ecommerce_user \
  -e POSTGRES_PASSWORD=ecommerce_password \
  -e POSTGRES_DB=ecommerce_dev \
  -p 5432:5432 \
  pgvector/pgvector:pg15-latest

# Terminal 2 - Redis
docker run -d \
  --name ecommerce-redis \
  -p 6379:6379 \
  redis:7-alpine
```

### 6. Initialize Database

```bash
cd backend

# Run migrations
alembic upgrade head

# Seed initial data (if available)
python scripts/seed_data.py
```

### 7. Start Development Servers

**Backend API:**
```bash
cd backend
# Activate venv first!
source venv/bin/activate  # macOS/Linux
# or
venv\Scripts\activate     # Windows

# Start server
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```

**Frontend:**
```bash
cd frontend
npm run dev
```

### 8. Access Applications

- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8000
- **API Docs (Swagger)**: http://localhost:8000/docs
- **API Docs (ReDoc)**: http://localhost:8000/redoc
- **pgAdmin**: http://localhost:5050

---

## 📁 Project Structure Overview

```
backend/
├── app/
│   ├── main.py              # FastAPI app entry point
│   ├── config.py            # Configuration
│   ├── api/                 # API routes
│   ├── models/              # SQLAlchemy models
│   ├── schemas/             # Pydantic schemas
│   ├── services/            # Business logic
│   ├── ai/                  # AI agents
│   ├── db/                  # Database
│   ├── cache/               # Redis cache
│   └── utils/               # Utilities
├── tests/                   # Test files
├── requirements.txt         # Dependencies
└── pyproject.toml          # Poetry config (optional)

frontend/
├── src/
│   ├── main.tsx             # Entry point
│   ├── App.tsx              # Root component
│   ├── components/          # Reusable components
│   ├── pages/               # Page components
│   ├── services/            # API clients
│   ├── store/               # State management
│   ├── types/               # TypeScript types
│   └── utils/               # Utilities
├── public/                  # Static assets
├── package.json
├── tsconfig.json
└── vite.config.ts
```

---

## 🔧 Common Development Tasks

### Running Tests

```bash
# Backend - All tests
cd backend
pytest

# With coverage
pytest --cov=app --cov-report=html
coverage report

# Specific test file
pytest tests/unit/test_services.py

# Specific test
pytest tests/unit/test_services.py::test_search_products

# Watch mode
pytest-watch
```

```bash
# Frontend - All tests
cd frontend
npm run test

# With coverage
npm run test -- --coverage

# Watch mode
npm run test -- --watch

# Specific test
npm run test -- SearchComponent.test.tsx
```

### Code Quality

```bash
# Backend
cd backend

# Linting
flake8 app tests

# Format check
black --check app

# Format code
black app

# Import sorting
isort app

# Type checking
mypy app
```

```bash
# Frontend
cd frontend

# Linting
npm run lint

# Format check
npm run format:check

# Format code
npm run format
```

### Database Migrations

```bash
cd backend

# Create new migration (after model changes)
alembic revision --autogenerate -m "Add user_preferences column"

# Review migration file in alembic/versions/

# Apply migration
alembic upgrade head

# Rollback one migration
alembic downgrade -1

# Check migration status
alembic current
```

### Database Operations

```bash
# Connect to PostgreSQL
psql postgresql://ecommerce_user:ecommerce_password@localhost:5432/ecommerce_dev

# Common queries:
\dt                     # List tables
\d table_name           # Describe table
SELECT * FROM users;    # Query data
```

### Redis Operations

```bash
# Connect to Redis
redis-cli

# Common commands:
PING                    # Test connection
KEYS *                  # List all keys
GET key_name            # Get value
DEL key_name            # Delete key
FLUSHDB                 # Clear all keys (DANGEROUS!)
```

---

## 🤖 Working with AI Components

### Adding a New AI Agent

**1. Create agent file** in `backend/app/ai/agents/my_agent.py`:

```python
from app.ai.base_agent import BaseAgent

class MyAgent(BaseAgent):
    """Description of what this agent does"""
    
    async def execute(self, input_data: dict) -> dict:
        """Execute agent logic"""
        # Implement logic here
        return {"result": "..."}
```

**2. Register in orchestrator** in `backend/app/ai/orchestrator.py`:

```python
from app.ai.agents.my_agent import MyAgent

class AIOrchestrator:
    def __init__(self):
        self.my_agent = MyAgent()
    
    async def route(self, intent: str, context: dict):
        if intent == "my_intent":
            return await self.my_agent.execute(context)
```

**3. Add tests** in `backend/tests/ai/test_my_agent.py`:

```python
import pytest
from app.ai.agents.my_agent import MyAgent

@pytest.mark.asyncio
async def test_my_agent_basic():
    agent = MyAgent()
    result = await agent.execute({"input": "test"})
    assert "result" in result
```

---

## 📝 Writing Backend Code

### Creating a New API Endpoint

**1. Define schema** in `backend/app/schemas/my_schema.py`:

```python
from pydantic import BaseModel, Field
from typing import Optional

class MyItemCreate(BaseModel):
    name: str = Field(..., min_length=1, max_length=100)
    description: Optional[str] = None

class MyItem(MyItemCreate):
    id: int
    created_at: datetime
```

**2. Create route** in `backend/app/api/v1/my_routes.py`:

```python
from fastapi import APIRouter, Depends, HTTPException
from sqlalchemy.orm import Session
from app.core.dependencies import get_db
from app.schemas.my_schema import MyItem, MyItemCreate
from app.services import my_service

router = APIRouter(prefix="/my-items", tags=["my-items"])

@router.get("/", response_model=List[MyItem])
async def list_items(db: Session = Depends(get_db)):
    """List all items"""
    return my_service.get_all_items(db)

@router.post("/", response_model=MyItem)
async def create_item(item: MyItemCreate, db: Session = Depends(get_db)):
    """Create new item"""
    return my_service.create_item(db, item)
```

**3. Create service** in `backend/app/services/my_service.py`:

```python
from sqlalchemy.orm import Session
from app.models.my_model import MyModel
from app.schemas.my_schema import MyItemCreate

def create_item(db: Session, item: MyItemCreate):
    db_item = MyModel(**item.dict())
    db.add(db_item)
    db.commit()
    db.refresh(db_item)
    return db_item
```

**4. Add tests** in `backend/tests/api/test_my_routes.py`:

```python
def test_list_items(client):
    response = client.get("/api/v1/my-items/")
    assert response.status_code == 200
    assert isinstance(response.json(), list)
```

---

## 🎨 Writing Frontend Code

### Creating a New Component

**1. Create component** in `frontend/src/components/MyComponent.tsx`:

```typescript
import React from 'react';

interface MyComponentProps {
  title: string;
  onSubmit?: (data: any) => void;
}

export const MyComponent: React.FC<MyComponentProps> = ({ 
  title, 
  onSubmit 
}) => {
  return (
    <div className="my-component">
      <h1>{title}</h1>
      {/* Component JSX */}
    </div>
  );
};
```

**2. Add tests** in `frontend/src/components/MyComponent.test.tsx`:

```typescript
import { render, screen } from '@testing-library/react';
import { MyComponent } from './MyComponent';

describe('MyComponent', () => {
  it('renders title', () => {
    render(<MyComponent title="Test" />);
    expect(screen.getByText('Test')).toBeInTheDocument();
  });
});
```

**3. Use in page** in `frontend/src/pages/MyPage.tsx`:

```typescript
import { MyComponent } from '../components/MyComponent';

export const MyPage = () => {
  return (
    <div>
      <MyComponent title="My Page" />
    </div>
  );
};
```

---

## 🐛 Debugging

### Backend Debugging

```python
# Add print statements
print(f"Debug: {variable}")

# Use debugger
import pdb; pdb.set_trace()

# Or with breakpoint() (Python 3.7+)
breakpoint()
```

**VS Code Debug Configuration** (`.vscode/launch.json`):

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "name": "Python: FastAPI",
      "type": "python",
      "request": "launch",
      "module": "uvicorn",
      "args": ["app.main:app", "--reload"],
      "jinja": true,
      "cwd": "${workspaceFolder}/backend"
    }
  ]
}
```

### Frontend Debugging

```typescript
// Console logging
console.log('Debug:', variable);

// Debugger
debugger;

// Browser DevTools
// F12 → Sources tab
```

---

## 📊 Monitoring and Logging

### Backend Logging

```python
import logging

logger = logging.getLogger(__name__)

logger.debug("Debug message")
logger.info("Info message")
logger.warning("Warning message")
logger.error("Error message")
logger.critical("Critical error")
```

### View Logs

```bash
# Docker logs
docker-compose logs -f backend

# File logs (if configured)
tail -f logs/app.log
```

---

## 🚨 Common Issues

### PostgreSQL Connection Error
```
ERROR: could not connect to server
```
**Solution:**
```bash
# Check if PostgreSQL is running
docker ps | grep postgres

# Start if needed
docker-compose up -d postgres
```

### Redis Connection Error
```
ERROR: Error 111 connecting to localhost:6379
```
**Solution:**
```bash
# Check if Redis is running
docker ps | grep redis

# Start if needed
docker-compose up -d redis
```

### Port Already in Use
```bash
# Find process using port
lsof -i :8000

# Kill process
kill -9 <PID>

# Or use different port
uvicorn app.main:app --port 8001
```

### Python Virtual Environment Not Activated
```bash
# Check if activated (should see (venv) prefix)
python --version

# Activate if needed
source venv/bin/activate  # macOS/Linux
```

---

## 🔗 Useful Commands Cheat Sheet

```bash
# Backend
cd backend
source venv/bin/activate
pip install -r requirements.txt
pytest
black app
flake8 app
mypy app
alembic upgrade head
uvicorn app.main:app --reload

# Frontend
cd frontend
npm install
npm run dev
npm run build
npm run test
npm run lint
npm run format

# Docker
docker-compose up -d
docker-compose down
docker-compose logs -f
docker-compose ps
```

---

## 📚 Resources

- [FastAPI Documentation](https://fastapi.tiangolo.com/)
- [SQLAlchemy Guide](https://docs.sqlalchemy.org/)
- [React Documentation](https://react.dev)
- [TypeScript Handbook](https://www.typescriptlang.org/docs/)
- [Docker Documentation](https://docs.docker.com/)
- [PostgreSQL Docs](https://www.postgresql.org/docs/)
- [Redis Documentation](https://redis.io/documentation)

---

## 🆘 Getting Help

1. Check existing GitHub Issues
2. Search documentation
3. Ask in GitHub Discussions
4. Review similar code in project
5. Check stack overflow

---

**Happy coding!** 🚀

