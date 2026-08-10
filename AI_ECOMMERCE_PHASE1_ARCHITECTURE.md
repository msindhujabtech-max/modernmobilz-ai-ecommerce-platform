# AI E-Commerce Platform - Phase 1: Architecture & GitHub Setup

> **Phase Status**: Planning & Architecture Design
> **Date**: August 2026
> **Status**: DO NOT IMPLEMENT - Architecture Only

---

## 1. SYSTEM ARCHITECTURE

### High-Level Architecture Diagram

```mermaid
graph TB
    subgraph Client["🖥️ Client Layer"]
        WEB["React + TypeScript + Vite<br/>Tailwind CSS UI"]
    end
    
    subgraph API["🔌 API Gateway Layer"]
        GATEWAY["FastAPI Server<br/>Pydantic Validation<br/>Authentication/JWT"]
    end
    
    subgraph AI["🤖 AI Orchestration Layer"]
        ORCHESTRATOR["AI Orchestrator<br/>LangGraph/Custom Router"]
        AGENTS["AI Agents<br/>• Search Agent<br/>• Recommendation Agent<br/>• RAG Agent<br/>• Analytics Agent<br/>• Order Agent<br/>• Inventory Agent<br/>• Review Agent<br/>• Report Agent"]
        TOOLS["Tool Functions<br/>• Database Queries<br/>• LLM Calls<br/>• Vector Search<br/>• Business Logic"]
    end
    
    subgraph Data["💾 Data & Cache Layer"]
        POSTGRES["PostgreSQL<br/>Transactional Data<br/>Customer, Order, Product"]
        PGVECTOR["pgvector Extension<br/>Embeddings Storage<br/>Semantic Search"]
        REDIS["Redis Cache<br/>Session Management<br/>Rate Limiting<br/>Hot Data"]
    end
    
    subgraph External["🌐 External Services"]
        LLM["LLM APIs<br/>OpenAI / Anthropic<br/>Embeddings Model"]
    end
    
    WEB -->|REST/WebSocket| GATEWAY
    GATEWAY -->|Route Request| ORCHESTRATOR
    ORCHESTRATOR -->|Select & Execute| AGENTS
    AGENTS -->|Use Tools| TOOLS
    TOOLS -->|Query| POSTGRES
    TOOLS -->|Vector Search| PGVECTOR
    TOOLS -->|Cache/Session| REDIS
    TOOLS -->|Call| LLM
    
    style Client fill:#e1f5ff
    style API fill:#f3e5f5
    style AI fill:#fff3e0
    style Data fill:#e8f5e9
    style External fill:#fce4ec
```

### Architecture Component Responsibilities

| Component | Responsibility | Technology |
|-----------|-----------------|------------|
| **React Frontend** | User interface, state management, real-time updates | React 18, TypeScript, Vite, Tailwind CSS |
| **FastAPI Gateway** | HTTP routing, authentication, request validation, rate limiting | FastAPI, Pydantic, Uvicorn |
| **AI Orchestrator** | Routes requests to appropriate AI agents, manages context | LangGraph (recommended) or custom Python |
| **AI Agents** | Specialized domain logic for search, recommendations, analytics | Python, LLM-based decision making |
| **Tool Functions** | Database queries, API calls, business calculations | SQLAlchemy, Python functions |
| **PostgreSQL** | Primary transactional data store | PostgreSQL 15+ |
| **pgvector** | Vector embeddings for semantic search | pgvector extension |
| **Redis** | Caching, sessions, rate limiting, real-time data | Redis 7+ |
| **LLM** | Natural language understanding, generation, embeddings | OpenAI, Anthropic, Local alternatives |

---

## 2. AI ARCHITECTURE

### AI Orchestration Diagram

```mermaid
graph TD
    subgraph Request["Incoming Request"]
        REQ["User Query/Action"]
    end
    
    subgraph Router["Request Router<br/>(AI Orchestrator)"]
        CLASSIFIER["Classify Intent"]
        CONTEXT["Extract Context"]
        ROUTE["Route to Agent"]
    end
    
    subgraph Agents["AI Agents Layer"]
        SEARCH["🔍 Search Agent<br/>Full-text & semantic search<br/>Use: Product discovery"]
        REC["⭐ Recommendation Agent<br/>Collaborative filtering<br/>Use: Personalized recommendations"]
        RAG["📚 RAG Agent<br/>Vector DB retrieval<br/>Use: Product details, FAQ"]
        SQL["📊 SQL Analytics Agent<br/>Natural language to SQL<br/>Use: Business reports"]
        ORDER["🛒 Order Agent<br/>Conversation flow<br/>Use: Order assistance"]
        INVENTORY["📦 Inventory Agent<br/>Stock management<br/>Use: Availability checks"]
        REVIEW["💬 Review Agent<br/>Sentiment analysis<br/>Use: Review analysis"]
        REPORT["📈 Report Agent<br/>Data aggregation<br/>Use: Executive reports"]
    end
    
    subgraph Tools["Tool Functions"]
        DBQUERY["Database Queries"]
        LLMCALL["LLM API Calls"]
        VECTOR["Vector Search"]
        CACHE["Cache Lookup"]
        CALC["Business Logic"]
    end
    
    subgraph Execute["Execution & Response"]
        RESULT["Format Result"]
        RESPONSE["Return to Client"]
    end
    
    REQ -->|Input| CLASSIFIER
    CLASSIFIER -->|Intent| CONTEXT
    CONTEXT -->|Enrich| ROUTE
    
    ROUTE -->|Search Query| SEARCH
    ROUTE -->|Personalization| REC
    ROUTE -->|Knowledge| RAG
    ROUTE -->|Analytics| SQL
    ROUTE -->|Conversation| ORDER
    ROUTE -->|Stock| INVENTORY
    ROUTE -->|Sentiment| REVIEW
    ROUTE -->|Reports| REPORT
    
    SEARCH -->|Use| TOOLS
    REC -->|Use| TOOLS
    RAG -->|Use| TOOLS
    SQL -->|Use| TOOLS
    ORDER -->|Use| TOOLS
    INVENTORY -->|Use| TOOLS
    REVIEW -->|Use| TOOLS
    REPORT -->|Use| TOOLS
    
    TOOLS -->|Result| RESULT
    RESULT -->|Format| RESPONSE
    
    style Router fill:#fff3e0
    style Agents fill:#f3e5f5
    style Tools fill:#e8f5e9
```

### AI Agent Responsibilities

| Agent | Responsibility | When to Use | Input | Output |
|-------|-----------------|------------|-------|--------|
| **Search Agent** | Full-text and semantic product search | User searching for products | Query text | Ranked results with scores |
| **Recommendation Agent** | Personalized product recommendations | Homepage, upsell, cross-sell | User profile, browsing history | Recommended products |
| **RAG Agent** | Retrieve knowledge from vector DB | Product details, FAQ, specifications | Question about products | Retrieved context + LLM response |
| **SQL Analytics Agent** | Convert natural language to SQL | Dashboard queries, reports | Business question | Query results, charts |
| **Order Agent** | Assist with order creation | Customer checkout flow | Order requirements | Suggested cart, recommendations |
| **Inventory Agent** | Manage and check inventory | Availability checks, reordering | Product ID | Stock levels, reorder alerts |
| **Review Agent** | Analyze reviews and sentiment | Review management, quality control | Review text | Sentiment, key phrases, summary |
| **Report Agent** | Generate business reports | Executive dashboards | Report type, filters | Formatted report data |

### Orchestration Strategy Recommendation

**Decision: LangGraph + Custom Router** ✅

**Reasoning:**
- **LangGraph**: Handle complex multi-agent workflows with state management
- **Custom Router**: Simple Python logic to classify intent and route to agents
- **Hybrid Approach**: Best balance between structure (LangGraph) and simplicity (custom code)

**Why NOT pure LangChain:**
- LangChain is more for single-agent chains
- Overkill for routing logic

**Why NOT pure custom:**
- LangGraph provides state management, error handling, streaming

**Architecture:**
```python
# AI Orchestrator - Pseudo code
class AIOrchestrator:
    def route_request(self, user_message: str) -> str:
        # 1. Classify intent using LLM
        intent = self.classify_intent(user_message)
        
        # 2. Get appropriate agent
        agent = self.get_agent(intent)
        
        # 3. Execute using LangGraph workflow
        result = agent.run(user_message)
        
        # 4. Return result
        return result
```

---

## 3. DATABASE ARCHITECTURE

### Entity Relationship Diagram

```mermaid
erDiagram
    CUSTOMER ||--o{ ORDER : places
    CUSTOMER ||--o{ REVIEW : writes
    CUSTOMER ||--o{ WISHLIST : has
    PRODUCT ||--o{ ORDER_ITEM : "ordered in"
    PRODUCT ||--o{ REVIEW : "reviewed in"
    PRODUCT ||--o{ INVENTORY : tracks
    PRODUCT ||--o{ CATEGORY : "belongs to"
    PRODUCT ||--o{ PRODUCT_EMBEDDING : has
    ORDER ||--o{ ORDER_ITEM : contains
    ORDER ||--o{ PAYMENT : has
    CATEGORY ||--o{ PRODUCT : contains
    PROMOTION ||--o{ ORDER : applies
    WAREHOUSE ||--o{ INVENTORY : manages

    CUSTOMER {
        int customer_id PK
        string email UK
        string password_hash
        string first_name
        string last_name
        string phone
        jsonb preferences
        datetime created_at
        datetime updated_at
    }

    PRODUCT {
        int product_id PK
        string sku UK
        string name
        text description
        decimal price
        decimal cost
        int category_id FK
        jsonb attributes
        int rating_count
        float average_rating
        datetime created_at
        datetime updated_at
    }

    PRODUCT_EMBEDDING {
        int embedding_id PK
        int product_id FK
        vector embedding
        string embedding_model
        datetime created_at
    }

    CATEGORY {
        int category_id PK
        string name UK
        text description
        int parent_category_id FK
        datetime created_at
    }

    ORDER {
        int order_id PK
        int customer_id FK
        decimal total_amount
        string status
        string shipping_address
        string billing_address
        datetime created_at
        datetime updated_at
    }

    ORDER_ITEM {
        int order_item_id PK
        int order_id FK
        int product_id FK
        int quantity
        decimal unit_price
        decimal discount
    }

    PAYMENT {
        int payment_id PK
        int order_id FK
        string method
        string status
        decimal amount
        datetime processed_at
    }

    INVENTORY {
        int inventory_id PK
        int product_id FK
        int warehouse_id FK
        int quantity_on_hand
        int quantity_reserved
        int reorder_level
    }

    WAREHOUSE {
        int warehouse_id PK
        string name
        string location
        jsonb coordinates
    }

    REVIEW {
        int review_id PK
        int product_id FK
        int customer_id FK
        int rating
        text content
        string sentiment
        datetime created_at
        datetime updated_at
    }

    WISHLIST {
        int wishlist_id PK
        int customer_id FK
        int product_id FK
        datetime added_at
    }

    PROMOTION {
        int promotion_id PK
        string code UK
        string description
        decimal discount_percent
        decimal discount_amount
        datetime start_date
        datetime end_date
        int max_uses
        int current_uses
    }
```

### Database Schema Details

#### Core Tables

**CUSTOMER**
- Stores user authentication and profile data
- Email is unique (UK)
- Preferences stored as JSONB for flexibility
- Timestamps for audit trail

**PRODUCT**
- Core product information
- SKU is unique for inventory management
- Attributes as JSONB for flexible product properties
- Rating stored for quick access

**PRODUCT_EMBEDDING** ⭐ **pgvector**
- Stores vector embeddings for semantic search
- One embedding per model version
- Allows finding similar products

**CATEGORY**
- Hierarchical product categorization
- Parent category allows nested categories

**ORDER & ORDER_ITEM**
- Order header and line items
- Denormalized unit_price for historical accuracy

**INVENTORY**
- Stock tracking across warehouses
- Quantity on hand vs reserved (for pending orders)
- Reorder level for alerts

**REVIEW**
- Customer reviews with sentiment (analyzed by AI)
- Mutable rating allows updates
- Sentiment field populated by Review Agent

**WISHLIST**
- Simple many-to-many for customer favorites

**PROMOTION**
- Discount campaigns
- Tracks usage for limits

#### pgvector Strategy

**What to vectorize:**
1. **Product Embeddings** (PRODUCT_EMBEDDING table)
   - Use 1536-dim OpenAI embeddings
   - Index for similarity search
   - Enable semantic product discovery

2. **Customer Preferences** (future enhancement)
   - User behavioral embeddings
   - For personalized recommendations

**What NOT to vectorize:**
- Reviews (too much data)
- Order history (transactional, use relational queries)

#### Redis Cache Strategy

**Cache Keys:**
- `product:{product_id}` → Product details
- `user_session:{session_id}` → User session
- `recommendations:{customer_id}` → Cached recommendations (TTL: 1 hour)
- `search_results:{query_hash}` → Search results (TTL: 30 min)
- `top_products:{category_id}` → Trending products (TTL: 6 hours)

---

## 4. REPOSITORY STRUCTURE

```
ai-ecommerce-platform/
│
├── 📄 README.md                          # Project overview
├── 📄 .gitignore                         # Git ignore rules
├── 📄 .env.example                       # Environment template
├── 📄 LICENSE                            # MIT License
├── 📄 ARCHITECTURE.md                    # This file
├── 📄 DEVELOPMENT.md                     # Developer guide
├── 📄 CONTRIBUTING.md                    # Contribution guidelines
│
├── 🔧 backend/                           # FastAPI backend
│   ├── app/
│   │   ├── __init__.py
│   │   ├── main.py                       # FastAPI app entry
│   │   ├── config.py                     # Configuration
│   │   │
│   │   ├── api/                          # API routes
│   │   │   ├── __init__.py
│   │   │   ├── v1/
│   │   │   │   ├── __init__.py
│   │   │   │   ├── products.py           # Product endpoints
│   │   │   │   ├── orders.py             # Order endpoints
│   │   │   │   ├── search.py             # Search endpoints
│   │   │   │   ├── recommendations.py    # Recommendation endpoints
│   │   │   │   ├── auth.py               # Auth endpoints
│   │   │   │   └── analytics.py          # Analytics endpoints
│   │   │
│   │   ├── core/                         # Core functionality
│   │   │   ├── __init__.py
│   │   │   ├── security.py               # JWT, auth logic
│   │   │   ├── dependencies.py           # FastAPI dependencies
│   │   │   └── constants.py              # Constants
│   │   │
│   │   ├── models/                       # SQLAlchemy models
│   │   │   ├── __init__.py
│   │   │   ├── customer.py
│   │   │   ├── product.py
│   │   │   ├── order.py
│   │   │   ├── review.py
│   │   │   ├── inventory.py
│   │   │   └── base.py                   # Base model with timestamps
│   │   │
│   │   ├── schemas/                      # Pydantic schemas
│   │   │   ├── __init__.py
│   │   │   ├── customer.py
│   │   │   ├── product.py
│   │   │   ├── order.py
│   │   │   └── base.py
│   │   │
│   │   ├── services/                     # Business logic
│   │   │   ├── __init__.py
│   │   │   ├── product_service.py
│   │   │   ├── order_service.py
│   │   │   ├── user_service.py
│   │   │   └── inventory_service.py
│   │   │
│   │   ├── ai/                           # 🤖 AI Orchestration
│   │   │   ├── __init__.py
│   │   │   ├── orchestrator.py           # Main AI router
│   │   │   ├── base_agent.py             # Base agent class
│   │   │   ├── agents/                   # Individual agents
│   │   │   │   ├── __init__.py
│   │   │   │   ├── search_agent.py
│   │   │   │   ├── recommendation_agent.py
│   │   │   │   ├── rag_agent.py
│   │   │   │   ├── analytics_agent.py
│   │   │   │   ├── order_agent.py
│   │   │   │   ├── inventory_agent.py
│   │   │   │   ├── review_agent.py
│   │   │   │   └── report_agent.py
│   │   │   ├── tools/                    # Tool functions for agents
│   │   │   │   ├── __init__.py
│   │   │   │   ├── database_tools.py
│   │   │   │   ├── vector_tools.py
│   │   │   │   ├── llm_tools.py
│   │   │   │   └── business_tools.py
│   │   │   └── prompts/                  # LLM prompts
│   │   │       ├── __init__.py
│   │   │       ├── system_prompts.py
│   │   │       └── templates.py
│   │   │
│   │   ├── db/                           # Database access
│   │   │   ├── __init__.py
│   │   │   ├── database.py               # Connection & session
│   │   │   ├── migrations/               # Alembic migrations
│   │   │   │   ├── versions/
│   │   │   │   ├── env.py
│   │   │   │   ├── script.py.mako
│   │   │   │   └── alembic.ini
│   │   │   └── seeds/                    # Initial data
│   │   │       └── seed_data.py
│   │   │
│   │   ├── cache/                        # Redis cache layer
│   │   │   ├── __init__.py
│   │   │   ├── redis_client.py
│   │   │   └── cache_keys.py
│   │   │
│   │   ├── utils/                        # Utility functions
│   │   │   ├── __init__.py
│   │   │   ├── logger.py
│   │   │   ├── validators.py
│   │   │   └── decorators.py
│   │   │
│   │   └── exceptions/                   # Custom exceptions
│   │       ├── __init__.py
│   │       └── exceptions.py
│   │
│   ├── tests/                            # Backend tests
│   │   ├── __init__.py
│   │   ├── conftest.py                   # Pytest fixtures
│   │   ├── unit/
│   │   │   ├── test_services.py
│   │   │   ├── test_models.py
│   │   │   └── test_utils.py
│   │   ├── integration/
│   │   │   ├── test_api.py
│   │   │   ├── test_database.py
│   │   │   └── test_cache.py
│   │   └── ai/
│   │       ├── test_agents.py
│   │       └── test_orchestrator.py
│   │
│   ├── requirements.txt                  # Python dependencies
│   ├── Dockerfile                        # Backend Docker image
│   └── pyproject.toml                    # Poetry config (optional)
│
├── 🎨 frontend/                          # React frontend
│   ├── src/
│   │   ├── main.tsx
│   │   ├── index.css
│   │   ├── App.tsx
│   │   │
│   │   ├── components/                   # Reusable components
│   │   │   ├── layout/
│   │   │   ├── product/
│   │   │   ├── search/
│   │   │   ├── cart/
│   │   │   ├── order/
│   │   │   ├── user/
│   │   │   └── common/
│   │   │
│   │   ├── pages/                        # Page components
│   │   │   ├── Home.tsx
│   │   │   ├── ProductDetail.tsx
│   │   │   ├── SearchResults.tsx
│   │   │   ├── Cart.tsx
│   │   │   ├── Checkout.tsx
│   │   │   ├── OrderHistory.tsx
│   │   │   └── Dashboard.tsx
│   │   │
│   │   ├── hooks/                        # Custom React hooks
│   │   │   ├── useSearch.ts
│   │   │   ├── useCart.ts
│   │   │   ├── useAuth.ts
│   │   │   └── useApi.ts
│   │   │
│   │   ├── services/                     # API client services
│   │   │   ├── api.ts                    # Axios client
│   │   │   ├── productService.ts
│   │   │   ├── orderService.ts
│   │   │   ├── searchService.ts
│   │   │   └── authService.ts
│   │   │
│   │   ├── store/                        # State management
│   │   │   ├── index.ts
│   │   │   ├── slices/
│   │   │   │   ├── authSlice.ts
│   │   │   │   ├── cartSlice.ts
│   │   │   │   ├── productSlice.ts
│   │   │   │   └── searchSlice.ts
│   │   │   └── hooks.ts
│   │   │
│   │   ├── types/                        # TypeScript types
│   │   │   ├── index.ts
│   │   │   ├── product.ts
│   │   │   ├── order.ts
│   │   │   ├── user.ts
│   │   │   └── api.ts
│   │   │
│   │   ├── utils/                        # Utility functions
│   │   │   ├── formatters.ts
│   │   │   ├── validators.ts
│   │   │   └── helpers.ts
│   │   │
│   │   └── config/                       # Configuration
│   │       └── constants.ts
│   │
│   ├── tests/                            # Frontend tests
│   │   ├── components/
│   │   ├── hooks/
│   │   ├── services/
│   │   └── setup.ts
│   │
│   ├── public/                           # Static assets
│   │   ├── favicon.ico
│   │   └── logo.svg
│   │
│   ├── package.json
│   ├── tsconfig.json
│   ├── vite.config.ts
│   ├── tailwind.config.js
│   ├── postcss.config.js
│   └── Dockerfile                        # Frontend Docker image
│
├── 🗄️ database/                          # Database scripts
│   ├── migrations/                       # Alembic migrations (symlink to backend)
│   ├── seeds/                            # Initial data seeds
│   │   └── seed_products.sql
│   ├── backups/                          # Database backups
│   └── pgvector_setup.sql                # pgvector initialization
│
├── 📚 docs/                              # Documentation
│   ├── ARCHITECTURE.md                   # This file
│   ├── DEVELOPMENT.md                    # Development guide
│   ├── API.md                            # API documentation
│   ├── AI_AGENTS.md                      # AI agent documentation
│   ├── DATABASE.md                       # Database schema details
│   ├── DEPLOYMENT.md                     # Deployment guide
│   ├── CONTRIBUTING.md                   # Contribution guidelines
│   ├── images/                           # Architecture diagrams
│   └── api/                              # OpenAPI schemas
│
├── 🐳 docker/
│   ├── backend.Dockerfile
│   ├── frontend.Dockerfile
│   ├── postgres.Dockerfile               # PostgreSQL with pgvector
│   ├── redis.Dockerfile
│   └── scripts/
│       ├── entrypoint.sh
│       └── health-check.sh
│
├── ⚙️ scripts/
│   ├── setup.sh                          # Initial project setup
│   ├── dev.sh                            # Start development environment
│   ├── test.sh                           # Run tests
│   ├── lint.sh                           # Linting and formatting
│   ├── migrate.sh                        # Database migrations
│   └── seed.sh                           # Seed initial data
│
├── 🔄 .github/
│   ├── workflows/
│   │   ├── backend-tests.yml             # Backend CI
│   │   ├── frontend-tests.yml            # Frontend CI
│   │   ├── lint.yml                      # Linting checks
│   │   └── deploy.yml                    # Deployment (future)
│   ├── ISSUE_TEMPLATE/
│   │   ├── bug_report.md
│   │   ├── feature_request.md
│   │   └── documentation.md
│   └── pull_request_template.md
│
├── docker-compose.yml                    # Local development setup
├── docker-compose.prod.yml               # Production setup
├── .dockerignore
├── .env.example                          # Environment template
├── .env.test                             # Test environment
├── .editorconfig                         # Editor configuration
├── .pre-commit-config.yaml               # Pre-commit hooks
│
└── Makefile                              # Common commands

```

### Directory Purpose Summary

| Directory | Purpose |
|-----------|---------|
| `backend/app/` | FastAPI application code |
| `backend/app/ai/` | 🤖 AI agents and orchestration |
| `backend/tests/` | Unit and integration tests |
| `frontend/src/` | React TypeScript source code |
| `database/` | Database migrations and seeds |
| `docs/` | Architecture, API, and development documentation |
| `docker/` | Docker configuration files |
| `scripts/` | Development and deployment scripts |
| `.github/workflows/` | CI/CD GitHub Actions |
| `.github/ISSUE_TEMPLATE/` | GitHub issue templates |

---

## 5. GIT BRANCHING STRATEGY

### Branch Structure

```mermaid
gitGraph
    commit id: "Initial commit"
    commit id: "Setup Phase 1"
    
    branch develop
    checkout develop
    commit id: "Base setup"
    
    branch feature/db-schema
    checkout feature/db-schema
    commit id: "Add DB models"
    commit id: "Add migrations"
    checkout develop
    merge feature/db-schema
    
    branch feature/api-foundation
    checkout feature/api-foundation
    commit id: "FastAPI setup"
    checkout develop
    merge feature/api-foundation
    
    branch feature/auth-system
    checkout feature/auth-system
    commit id: "JWT auth"
    checkout develop
    merge feature/auth-system
    
    checkout main
    merge develop tag: "v0.1.0"
    
    checkout develop
    branch hotfix/security-patch
    checkout hotfix/security-patch
    commit id: "Fix security issue"
    checkout main
    merge hotfix/security-patch
    checkout develop
    merge hotfix/security-patch
```

### Branch Naming Convention

**Format:** `{type}/{description}`

**Types:**
- `main` - Production-ready code (protected)
- `develop` - Development integration branch
- `feature/*` - New features (from develop)
- `bugfix/*` - Bug fixes (from develop)
- `hotfix/*` - Production fixes (from main)
- `docs/*` - Documentation only
- `chore/*` - Maintenance and configuration

**Examples:**
```
feature/ai-search-agent
feature/product-recommendation
bugfix/payment-validation
hotfix/security-sql-injection
docs/architecture-guide
chore/update-dependencies
```

### Should We Use `develop` Branch?

**RECOMMENDATION: YES** ✅

**Reasons:**
1. **Staging environment** - Test before production
2. **Team collaboration** - Multiple features in parallel
3. **Release management** - Release from develop, hotfixes from main
4. **CI/CD pipeline** - Separate workflows for develop vs main
5. **Professional standard** - Industry best practice for medium+ projects

**Branch Protection Rules:**
```
main:
  - Require pull request reviews (2 approvals)
  - Require status checks to pass
  - Dismiss stale PR approvals
  - Include administrators
  
develop:
  - Require pull request reviews (1 approval)
  - Require status checks to pass
  - Dismiss stale PR approvals
```

---

## 6. COMMIT CONVENTION

### Conventional Commits Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Commit Types

| Type | Purpose | Example |
|------|---------|---------|
| `feat` | New feature | `feat(search): add semantic search with embeddings` |
| `fix` | Bug fix | `fix(order): handle null payment status` |
| `refactor` | Code refactoring (no feature/fix) | `refactor(db): optimize query performance` |
| `perf` | Performance improvement | `perf(cache): add redis caching layer` |
| `test` | Add/update tests | `test(auth): add JWT validation tests` |
| `docs` | Documentation changes | `docs: add API authentication guide` |
| `style` | Code style (formatting, semicolons) | `style: format code with black formatter` |
| `chore` | Maintenance, dependencies | `chore(deps): update fastapi to v0.104` |
| `ci` | CI/CD changes | `ci: add automated testing workflow` |
| `build` | Build system changes | `build: update docker image base` |

### Scope (Optional but Recommended)

```
feat(auth): add OAuth2 integration
feat(product): implement product filtering
feat(ai/search): add semantic search
feat(db/migrations): create user preferences table
```

### Examples

**Good commits:**
```
feat(search): implement AI-powered product search
  
- Add semantic search using embeddings
- Integrate with pgvector
- Add caching for performance
- Include search ranking algorithm

Closes #45
```

```
fix(order): prevent duplicate order creation

Race condition in checkout flow caused duplicate orders
when network latency created multiple requests.

Added optimistic locking with version field.

Fixes #123
```

```
test(recommendation): add unit tests for collaborative filtering

Coverage: 85% → 92%
Lines affected: 156
```

```
docs: add architecture documentation for Phase 1

- Add system architecture diagram
- Add AI orchestration guide
- Add database schema design
- Add repository structure guide
```

**Bad commits (what to AVOID):**
```
✗ updated stuff
✗ bug fixes
✗ asdf
✗ fix everything
```

---

## 7. PULL REQUEST GUIDELINES

### Every PR Must Include

1. **Clear Title**
   ```
   feat(product-search): implement semantic search with embeddings
   ```

2. **Description**
   ```markdown
   ## Description
   Implements semantic product search using OpenAI embeddings and pgvector.
   
   ## Type of Change
   - [x] New feature
   - [ ] Bug fix
   - [ ] Breaking change
   
   ## Related Issues
   Closes #45
   
   ## Changes Made
   - Add ProductEmbedding model with pgvector support
   - Create search_agent.py for semantic search
   - Add embedding generation pipeline
   - Cache search results in Redis
   
   ## Testing
   - [ ] Unit tests added (85% coverage)
   - [ ] Integration tests added
   - [ ] Manual testing completed
   
   ## Performance Impact
   - Search latency: <100ms for 100k products
   - Memory: +50MB for Redis cache
   
   ## Checklist
   - [x] Code follows style guidelines
   - [x] Self-review completed
   - [x] Comments added for complex logic
   - [x] Documentation updated
   - [x] No new warnings generated
   - [x] Tests pass locally
   ```

3. **Reviewers** - Assign at least 1 reviewer

4. **Labels** - Use labels:
   - `enhancement` - New feature
   - `bug` - Bug fix
   - `documentation` - Docs
   - `ai` - AI changes
   - `database` - Database changes
   - `urgent` - Needs quick review
   - `wip` - Work in progress

5. **Linked Issues** - Link related GitHub issues

6. **CI/CD Status** - Ensure all checks pass
   - ✅ Tests
   - ✅ Linting
   - ✅ Build

### PR Review Checklist

**Reviewer should verify:**
- [ ] Code quality and standards
- [ ] Tests are comprehensive
- [ ] No performance regressions
- [ ] Documentation is updated
- [ ] Security considerations addressed
- [ ] No merge conflicts
- [ ] Commit messages are clear

---

## 8. GITHUB ISSUES & MILESTONES

### Milestone Structure

```mermaid
timeline
    title AI E-Commerce Platform - Development Roadmap
    
    Phase 1: M1-M3 (Architecture)
        M1: Project Foundation
        M2: Core Database Setup
        M3: Backend Foundation
    
    Phase 2: M4-M7 (Core Features)
        M4: Authentication & Authorization
        M5: Product Management APIs
        M6: Order Management APIs
        M7: Inventory System
    
    Phase 3: M8-M10 (AI Features)
        M8: AI Orchestration Foundation
        M9: Search & Recommendations
        M10: RAG & Analytics
    
    Phase 4: M11-M13 (Advanced)
        M11: AI Agents
        M12: Frontend Development
        M13: Integration & Testing
    
    Phase 5: M14-M15 (Deployment)
        M14: Docker & CI/CD
        M15: Cloud Deployment (AWS/Azure)
```

### Detailed Milestones & Issues

#### **Milestone 1: Project Foundation** (Phase 1)
*Goal: Setup GitHub repo, architecture, and initial structure*

**GitHub Issues:**

```
[M1-001] Project Setup
- [ ] Create GitHub repository
- [ ] Configure branch protection rules
- [ ] Setup GitHub Actions
- [ ] Add team members
Priority: Critical
Assigned to: Tech Lead
```

```
[M1-002] Architecture Documentation
- [ ] Create ARCHITECTURE.md
- [ ] Create system architecture diagram
- [ ] Create AI architecture diagram
- [ ] Document technology stack decisions
Priority: High
Assigned to: Architect
```

```
[M1-003] Repository Structure
- [ ] Create directory structure
- [ ] Create initial files (.gitignore, README, etc)
- [ ] Add pre-commit hooks
- [ ] Create Makefile with common commands
Priority: High
Assigned to: DevOps Engineer
```

```
[M1-004] Development Environment
- [ ] Create docker-compose.yml
- [ ] Setup PostgreSQL + pgvector
- [ ] Setup Redis cache
- [ ] Create setup.sh script
Priority: High
Assigned to: DevOps Engineer
```

```
[M1-005] CI/CD Pipeline
- [ ] Create GitHub Actions workflows
- [ ] Setup linting checks
- [ ] Setup test runner
- [ ] Setup build process
Priority: High
Assigned to: DevOps Engineer
```

#### **Milestone 2: Core Database Setup** (Phase 1)
*Goal: Design and implement database schema*

**GitHub Issues:**

```
[M2-001] Database Schema Design
- [ ] Create ER diagram
- [ ] Document entity relationships
- [ ] Design pgvector strategy
- [ ] Design Redis cache keys
Priority: Critical
Assigned to: Database Architect
```

```
[M2-002] SQLAlchemy Models
- [ ] Create Customer model
- [ ] Create Product model
- [ ] Create Order/OrderItem models
- [ ] Create Inventory model
- [ ] Create Review model
- [ ] Add timestamps and audit fields
Priority: High
Assigned to: Backend Developer
```

```
[M2-003] Alembic Migrations
- [ ] Setup Alembic
- [ ] Create initial migration
- [ ] Add pgvector initialization
- [ ] Create migration for each table
Priority: High
Assigned to: Backend Developer
```

```
[M2-004] Database Seeding
- [ ] Create seed data for products
- [ ] Create seed data for categories
- [ ] Create seed data for users
- [ ] Create seed script
Priority: Medium
Assigned to: Backend Developer
```

#### **Milestone 3: Backend Foundation** (Phase 1)
*Goal: Setup FastAPI and core backend infrastructure*

**GitHub Issues:**

```
[M3-001] FastAPI Setup
- [ ] Create FastAPI application
- [ ] Setup Uvicorn server
- [ ] Configure CORS
- [ ] Add health check endpoint
Priority: Critical
Assigned to: Backend Developer
```

```
[M3-002] Configuration Management
- [ ] Create config.py with environment variables
- [ ] Create .env.example
- [ ] Add configuration validation
- [ ] Setup different environments (dev, test, prod)
Priority: High
Assigned to: Backend Developer
```

```
[M3-003] Pydantic Schemas
- [ ] Create base schema
- [ ] Create customer schemas (Create, Read, Update)
- [ ] Create product schemas
- [ ] Create order schemas
Priority: High
Assigned to: Backend Developer
```

```
[M3-004] Error Handling
- [ ] Create custom exception classes
- [ ] Create global exception handler
- [ ] Add validation error handler
- [ ] Add logging
Priority: High
Assigned to: Backend Developer
```

```
[M3-005] JWT Authentication
- [ ] Implement JWT token generation
- [ ] Implement JWT token validation
- [ ] Create login endpoint
- [ ] Create token refresh endpoint
Priority: High
Assigned to: Backend Developer
```

#### **Milestone 4: Authentication & Authorization** (Phase 2)
*Goal: Complete user authentication and authorization system*

**GitHub Issues:**

```
[M4-001] User Registration
- [ ] Create registration endpoint
- [ ] Add password hashing (bcrypt)
- [ ] Add email validation
- [ ] Add duplicate email check
Priority: High
```

```
[M4-002] Role-Based Access Control
- [ ] Create Role model
- [ ] Create Permission model
- [ ] Implement authorization decorators
- [ ] Add role-based route protection
Priority: High
```

#### **Milestone 5: Product Management APIs** (Phase 2)
*Goal: Create REST APIs for product management*

**GitHub Issues:**

```
[M5-001] Product CRUD APIs
- [ ] Create GET /products endpoint
- [ ] Create GET /products/{id} endpoint
- [ ] Create POST /products endpoint
- [ ] Create PUT /products/{id} endpoint
- [ ] Create DELETE /products/{id} endpoint
Priority: High
```

```
[M5-002] Product Filtering & Sorting
- [ ] Add category filter
- [ ] Add price range filter
- [ ] Add sorting (price, rating, newest)
- [ ] Add pagination
Priority: High
```

```
[M5-003] Product Search
- [ ] Implement full-text search
- [ ] Add search result ranking
- [ ] Add search caching
Priority: High
```

#### **Milestone 6: Order Management APIs** (Phase 2)
*Goal: Implement order creation, tracking, and management*

**GitHub Issues:**

```
[M6-001] Order Creation
- [ ] Create POST /orders endpoint
- [ ] Validate order items
- [ ] Calculate totals
- [ ] Create order confirmation
Priority: High
```

```
[M6-002] Order Tracking
- [ ] Create GET /orders endpoint
- [ ] Create GET /orders/{id} endpoint
- [ ] Add order status tracking
- [ ] Add order history
Priority: High
```

#### **Milestone 7: Inventory System** (Phase 2)
*Goal: Implement inventory management*

**GitHub Issues:**

```
[M7-001] Inventory Tracking
- [ ] Create inventory endpoints
- [ ] Implement stock checking
- [ ] Implement quantity reservations
Priority: High
```

#### **Milestone 8: AI Orchestration Foundation** (Phase 3)
*Goal: Build AI agent framework*

**GitHub Issues:**

```
[M8-001] AI Orchestrator
- [ ] Create orchestrator.py
- [ ] Implement intent classification
- [ ] Implement agent routing
- [ ] Add LangGraph integration
Priority: Critical
```

```
[M8-002] Base Agent Class
- [ ] Create base_agent.py
- [ ] Define agent interface
- [ ] Implement common methods
- [ ] Add error handling
Priority: High
```

```
[M8-003] Tool Functions
- [ ] Create database query tools
- [ ] Create LLM call tools
- [ ] Create vector search tools
- [ ] Create business logic tools
Priority: High
```

#### **Milestone 9: Search & Recommendations** (Phase 3)
*Goal: Implement AI-powered search and recommendations*

**GitHub Issues:**

```
[M9-001] Search Agent
- [ ] Implement full-text search
- [ ] Implement semantic search with embeddings
- [ ] Integrate with pgvector
- [ ] Add search ranking
Priority: High
```

```
[M9-002] Recommendation Agent
- [ ] Implement collaborative filtering
- [ ] Implement content-based recommendations
- [ ] Implement trending products logic
- [ ] Add caching strategy
Priority: High
```

```
[M9-003] Embeddings Pipeline
- [ ] Create embedding generation service
- [ ] Integrate with OpenAI API
- [ ] Store embeddings in pgvector
- [ ] Add batch processing
Priority: High
```

#### **Milestone 10: RAG & Analytics** (Phase 3)
*Goal: Build RAG and analytics agents*

**GitHub Issues:**

```
[M10-001] RAG Agent
- [ ] Implement document retrieval
- [ ] Integrate with vector DB
- [ ] Create response generation
- [ ] Add citation tracking
Priority: High
```

```
[M10-002] SQL Analytics Agent
- [ ] Implement NL to SQL translation
- [ ] Create query validation
- [ ] Implement result formatting
- [ ] Add query caching
Priority: High
```

#### **Milestone 11: AI Agents** (Phase 4)
*Goal: Implement specialized AI agents*

**GitHub Issues:**

```
[M11-001] Order Agent
- [ ] Implement order assistance logic
- [ ] Create order flow orchestration
- [ ] Add upsell/cross-sell logic
Priority: High
```

```
[M11-002] Inventory Agent
- [ ] Implement inventory alerts
- [ ] Create reorder recommendations
- [ ] Add stock level predictions
Priority: High
```

```
[M11-003] Review Agent
- [ ] Implement sentiment analysis
- [ ] Create review summarization
- [ ] Add quality assessment
Priority: Medium
```

```
[M11-004] Report Agent
- [ ] Implement report generation
- [ ] Create aggregation logic
- [ ] Add data visualization
Priority: Medium
```

#### **Milestone 12: Frontend Development** (Phase 4)
*Goal: Build React frontend*

**GitHub Issues:**

```
[M12-001] Frontend Setup
- [ ] Create React + TypeScript project
- [ ] Setup Vite build tool
- [ ] Setup Tailwind CSS
- [ ] Setup development environment
Priority: High
```

```
[M12-002] Product Listing & Search
- [ ] Create product list page
- [ ] Implement search UI
- [ ] Add filtering UI
- [ ] Add sorting UI
Priority: High
```

```
[M12-003] Product Details
- [ ] Create product detail page
- [ ] Show product images
- [ ] Show reviews and ratings
- [ ] Implement add to cart
Priority: High
```

```
[M12-004] Shopping Cart
- [ ] Implement cart management
- [ ] Show cart summary
- [ ] Implement quantity adjustment
- [ ] Add remove item functionality
Priority: High
```

```
[M12-005] Checkout Flow
- [ ] Create shipping form
- [ ] Create payment form
- [ ] Order confirmation
- [ ] Order tracking page
Priority: High
```

```
[M12-006] User Accounts
- [ ] Login/registration forms
- [ ] User profile page
- [ ] Order history page
- [ ] Wishlist functionality
Priority: High
```

#### **Milestone 13: Integration & Testing** (Phase 4)
*Goal: Comprehensive testing and integration*

**GitHub Issues:**

```
[M13-001] Unit Tests (Backend)
- [ ] Achieve 80%+ coverage
- [ ] Test all service layers
- [ ] Test all endpoints
Priority: High
```

```
[M13-002] Integration Tests (Backend)
- [ ] Test API workflows
- [ ] Test database operations
- [ ] Test cache integration
- [ ] Test AI agent calls
Priority: High
```

```
[M13-003] Frontend Tests
- [ ] Component tests
- [ ] Integration tests
- [ ] E2E tests
- [ ] Achieve 70%+ coverage
Priority: High
```

```
[M13-004] Performance Testing
- [ ] Load testing
- [ ] Stress testing
- [ ] Database query optimization
- [ ] API performance benchmarks
Priority: Medium
```

#### **Milestone 14: Docker & CI/CD** (Phase 5)
*Goal: Containerization and deployment pipeline*

**GitHub Issues:**

```
[M14-001] Docker Containerization
- [ ] Create backend Dockerfile
- [ ] Create frontend Dockerfile
- [ ] Create PostgreSQL Dockerfile
- [ ] Create Redis Dockerfile
- [ ] Create docker-compose.prod.yml
Priority: High
```

```
[M14-002] GitHub Actions Automation
- [ ] Setup automatic tests on PR
- [ ] Setup linting checks
- [ ] Setup automated builds
- [ ] Setup security scanning
Priority: High
```

#### **Milestone 15: Cloud Deployment** (Phase 5)
*Goal: Deploy to production cloud*

**GitHub Issues:**

```
[M15-001] AWS Deployment
- [ ] Setup RDS for PostgreSQL
- [ ] Setup ElastiCache for Redis
- [ ] Setup EC2 or ECS for backend
- [ ] Setup CloudFront for frontend
- [ ] Setup S3 for assets
Priority: High
```

```
[M15-002] Azure Deployment
- [ ] Setup Azure Database for PostgreSQL
- [ ] Setup Azure Cache for Redis
- [ ] Setup App Service for backend
- [ ] Setup Static Web Apps for frontend
Priority: High
```

---

## 9. ENVIRONMENT VARIABLES

### Required Environment Variables

#### **Database**
```
DATABASE_URL=postgresql://user:password@localhost:5432/ecommerce
DATABASE_POOL_SIZE=20
DATABASE_ECHO=false  # Set to true for SQL logging in development
PGVECTOR_DIMENSION=1536  # OpenAI embedding dimension
```

#### **Cache**
```
REDIS_URL=redis://localhost:6379/0
REDIS_CACHE_TTL=3600  # Default cache TTL in seconds
```

#### **API Configuration**
```
API_HOST=0.0.0.0
API_PORT=8000
API_ENV=development  # development, testing, production
DEBUG=true
```

#### **Security**
```
SECRET_KEY=your-super-secret-key-change-in-production
JWT_ALGORITHM=HS256
JWT_EXPIRATION_HOURS=24
JWT_REFRESH_EXPIRATION_DAYS=7
BCRYPT_ROUNDS=12
CORS_ORIGINS=http://localhost:3000,http://localhost:5173
```

#### **LLM & AI**
```
LLM_PROVIDER=openai  # openai, anthropic, local
LLM_MODEL=gpt-4
LLM_API_KEY=sk-... (GITHUB SECRET)
EMBEDDING_MODEL=text-embedding-3-small
EMBEDDING_API_KEY=sk-... (GITHUB SECRET)
EMBEDDING_DIMENSION=1536
```

#### **AWS (if deploying to AWS)**
```
AWS_REGION=us-east-1
AWS_ACCESS_KEY_ID=... (GITHUB SECRET)
AWS_SECRET_ACCESS_KEY=... (GITHUB SECRET)
S3_BUCKET_NAME=ecommerce-assets
RDS_ENDPOINT=...
```

#### **Azure (if deploying to Azure)**
```
AZURE_SUBSCRIPTION_ID=...
AZURE_RESOURCE_GROUP=ecommerce-rg
AZURE_LOCATION=eastus
AZURE_COSMOS_DB_ENDPOINT=...
AZURE_COSMOS_DB_KEY=... (GITHUB SECRET)
```

#### **Monitoring & Logging**
```
LOG_LEVEL=INFO  # DEBUG, INFO, WARNING, ERROR, CRITICAL
SENTRY_DSN=... (GITHUB SECRET, optional)
```

#### **Email (for notifications)**
```
SMTP_SERVER=smtp.gmail.com
SMTP_PORT=587
SMTP_USER=... (GITHUB SECRET)
SMTP_PASSWORD=... (GITHUB SECRET)
```

### Configuration by Environment

**`.env.example`** (Template - commit to repo)
```env
# Database
DATABASE_URL=postgresql://postgres:password@localhost:5432/ecommerce_dev
DATABASE_POOL_SIZE=20

# Cache
REDIS_URL=redis://localhost:6379/0

# API
API_HOST=0.0.0.0
API_PORT=8000
API_ENV=development
DEBUG=true

# Security (CHANGE IN PRODUCTION)
SECRET_KEY=dev-secret-key-change-me
JWT_ALGORITHM=HS256
JWT_EXPIRATION_HOURS=24
CORS_ORIGINS=http://localhost:3000

# LLM
LLM_PROVIDER=openai
LLM_API_KEY=sk-your-key-here
EMBEDDING_API_KEY=sk-your-key-here
```

**`.env.test`** (Test environment)
```env
DATABASE_URL=postgresql://postgres:password@localhost:5432/ecommerce_test
REDIS_URL=redis://localhost:6379/1
API_ENV=testing
DEBUG=false
SECRET_KEY=test-secret-key
```

**GitHub Secrets** (Never commit these)
```
PROD_DATABASE_URL
PROD_REDIS_URL
PROD_SECRET_KEY
LLM_API_KEY
EMBEDDING_API_KEY
AWS_ACCESS_KEY_ID
AWS_SECRET_ACCESS_KEY
SENTRY_DSN
```

### Where Values Go

| Value Type | Location | Reason |
|-----------|----------|--------|
| **Development Defaults** | `.env.example` | Shared with team |
| **Local Secrets** | `.env` (not committed) | gitignored, local only |
| **Test Secrets** | `.env.test` | For CI/CD testing |
| **Production Secrets** | GitHub Secrets | Encrypted, accessed via GitHub Actions |
| **Database URLs** | GitHub Secrets (PROD_*) | Never commit production credentials |
| **API Keys** | GitHub Secrets | LLM_API_KEY, EMBEDDING_API_KEY |
| **Cloud Credentials** | GitHub Secrets | AWS_*, AZURE_* |

---

## 10. GITHUB ACTIONS CI/CD WORKFLOWS

### CI Workflow Architecture

```mermaid
graph TB
    PUSH["Push to Repository"]
    
    PUSH --> TRIGGER{Which branch?}
    
    TRIGGER -->|develop| DEV_TESTS["Run Tests<br/>Backend + Frontend"]
    TRIGGER -->|main| PROD_CHECKS["Run Prod Checks<br/>Tests + Security"]
    TRIGGER -->|feature/*| FEATURE_CHECKS["Run Feature Checks<br/>Tests + Lint"]
    
    DEV_TESTS --> LINT["Linting & Format"]
    PROD_CHECKS --> SECURITY["Security Scan"]
    FEATURE_CHECKS --> UNIT["Unit Tests"]
    
    LINT --> BUILD["Build Images"]
    SECURITY --> BUILD
    UNIT --> BUILD
    
    BUILD --> SUCCESS{All Pass?}
    
    SUCCESS -->|Yes| MERGE["✅ Ready to Merge"]
    SUCCESS -->|No| FAIL["❌ Build Failed<br/>Fix Issues"]
    
    MERGE --> DEPLOY{Branch?}
    DEPLOY -->|main| PROD_DEPLOY["Deploy to Production"]
    DEPLOY -->|develop| STAGING["Deploy to Staging"]
    
    style MERGE fill:#90EE90
    style FAIL fill:#FFB6C6
```

### Workflow Files

#### **1. Backend Tests Workflow** (`.github/workflows/backend-tests.yml`)

```yaml
name: Backend Tests

on:
  push:
    branches: [ main, develop, feature/* ]
    paths:
      - 'backend/**'
      - '.github/workflows/backend-tests.yml'
  pull_request:
    branches: [ main, develop ]
    paths:
      - 'backend/**'

jobs:
  test:
    runs-on: ubuntu-latest
    
    services:
      postgres:
        image: pgvector/pgvector:pg15
        env:
          POSTGRES_PASSWORD: postgres
          POSTGRES_DB: ecommerce_test
        options: >-
          --health-cmd pg_isready
          --health-interval 10s
          --health-timeout 5s
          --health-retries 5
        ports:
          - 5432:5432
      
      redis:
        image: redis:7-alpine
        options: >-
          --health-cmd "redis-cli ping"
          --health-interval 10s
          --health-timeout 5s
          --health-retries 5
        ports:
          - 6379:6379
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up Python
      uses: actions/setup-python@v4
      with:
        python-version: '3.12'
        cache: 'pip'
    
    - name: Install dependencies
      run: |
        cd backend
        pip install -r requirements.txt
        pip install pytest pytest-cov pytest-asyncio
    
    - name: Lint with flake8
      run: |
        cd backend
        flake8 app tests --count --select=E9,F63,F7,F82 --show-source --statistics
    
    - name: Format check with black
      run: |
        cd backend
        black --check app tests
    
    - name: Type check with mypy
      run: |
        cd backend
        mypy app
    
    - name: Run tests with coverage
      env:
        DATABASE_URL: postgresql://postgres:postgres@localhost:5432/ecommerce_test
        REDIS_URL: redis://localhost:6379/0
        JWT_SECRET_KEY: test-secret-key
      run: |
        cd backend
        pytest tests/ \
          --cov=app \
          --cov-report=xml \
          --cov-report=html \
          -v
    
    - name: Upload coverage
      uses: codecov/codecov-action@v3
      with:
        files: ./backend/coverage.xml
        flags: backend
        name: backend-coverage
```

#### **2. Frontend Tests Workflow** (`.github/workflows/frontend-tests.yml`)

```yaml
name: Frontend Tests

on:
  push:
    branches: [ main, develop, feature/* ]
    paths:
      - 'frontend/**'
      - '.github/workflows/frontend-tests.yml'
  pull_request:
    branches: [ main, develop ]
    paths:
      - 'frontend/**'

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up Node.js
      uses: actions/setup-node@v3
      with:
        node-version: '18'
        cache: 'npm'
        cache-dependency-path: 'frontend/package-lock.json'
    
    - name: Install dependencies
      run: |
        cd frontend
        npm ci
    
    - name: Lint
      run: |
        cd frontend
        npm run lint
    
    - name: Type check
      run: |
        cd frontend
        npm run type-check
    
    - name: Build
      run: |
        cd frontend
        npm run build
    
    - name: Tests
      run: |
        cd frontend
        npm run test -- --coverage
    
    - name: Upload coverage
      uses: codecov/codecov-action@v3
      with:
        files: ./frontend/coverage/coverage-final.json
        flags: frontend
        name: frontend-coverage
```

#### **3. Linting Workflow** (`.github/workflows/lint.yml`)

```yaml
name: Lint & Format

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main, develop ]

jobs:
  lint:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    
    - name: Set up Python
      uses: actions/setup-python@v4
      with:
        python-version: '3.12'
    
    - name: Set up Node.js
      uses: actions/setup-node@v3
      with:
        node-version: '18'
    
    - name: Python linting
      run: |
        pip install flake8 black isort mypy
        cd backend
        flake8 app
        black --check app
        isort --check-only app
    
    - name: Frontend linting
      run: |
        cd frontend
        npm ci
        npm run lint
```

---

## 11. DEVELOPMENT WORKFLOW

### Step-by-Step Development Process

```
1. GitHub Issue Created
   └─ Clear description of feature/bug
   └─ Acceptance criteria defined
   └─ Assigned to developer
   └─ Added to milestone

2. Create Feature Branch
   └─ Branch name: feature/short-description
   └─ Branch from: develop
   └─ Command: git checkout -b feature/my-feature develop

3. Implement Feature
   └─ Write code
   └─ Add unit tests (70%+ coverage)
   └─ Update documentation
   └─ Follow commit conventions

4. Local Testing
   └─ Run: make test
   └─ Check coverage
   └─ Manual testing

5. Create Pull Request
   └─ Title: feat: descriptive title
   └─ Link issue: Closes #123
   └─ Add description with changes
   └─ Request reviewer
   └─ Ensure CI passes

6. Code Review
   └─ Reviewer checks code quality
   └─ Reviewer runs tests
   └─ Feedback & revisions

7. Merge to Develop
   └─ Squash commit: git merge --squash
   └─ Or keep commits: git merge (fast-forward if linear)
   └─ Delete feature branch

8. Deploy to Staging
   └─ Automatic deployment from develop
   └─ Run integration tests
   └─ Manual QA testing

9. Release to Main
   └─ Create release PR from develop → main
   └─ Tag version: v0.2.0
   └─ Deploy to production

10. Monitor Production
    └─ Check logs
    └─ Monitor performance
    └─ Track errors
```

---

