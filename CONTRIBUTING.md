# Contributing to AI E-Commerce Platform

Thank you for your interest in contributing! This document provides guidelines for contributing to the project.

---

## 🎯 Code of Conduct

- Be respectful and inclusive
- Provide constructive feedback
- Help others learn and grow
- Report issues professionally

---

## 🔄 Development Workflow

### 1. Fork and Clone

```bash
# Fork repository on GitHub
# Clone your fork
git clone https://github.com/yourusername/ai-ecommerce-platform.git
cd ai-ecommerce-platform

# Add upstream remote
git remote add upstream https://github.com/original/ai-ecommerce-platform.git
```

### 2. Create Feature Branch

```bash
# Update develop from upstream
git fetch upstream
git checkout develop
git merge upstream/develop

# Create feature branch
git checkout -b feature/your-feature-name
```

**Branch naming convention:**
- `feature/*` - New features
- `bugfix/*` - Bug fixes
- `hotfix/*` - Production fixes
- `docs/*` - Documentation
- `chore/*` - Maintenance

### 3. Make Changes

```bash
# Install dependencies
cd backend
pip install -r requirements.txt

# Or frontend
cd frontend
npm install
```

**Follow these guidelines:**
- Write clean, readable code
- Add comments for complex logic
- Follow PEP 8 (Python) or Prettier (JavaScript)
- Keep functions small and focused
- Use meaningful variable names

### 4. Write Tests

```bash
# Add unit tests for your changes
# Backend: tests/unit/
# Frontend: tests/

# Run tests
make test

# Check coverage
make coverage
```

**Target:** 70%+ code coverage

### 5. Commit Changes

Use Conventional Commits format:

```bash
git add .
git commit -m "type(scope): subject"

# Examples:
git commit -m "feat(search): add semantic search"
git commit -m "fix(auth): handle expired tokens"
git commit -m "test(order): add checkout flow tests"
git commit -m "docs: update API documentation"
```

**Commit types:**
- `feat:` New feature
- `fix:` Bug fix
- `test:` Add tests
- `docs:` Documentation
- `refactor:` Code refactoring
- `perf:` Performance improvement
- `style:` Code style (formatting)
- `chore:` Dependencies, configuration
- `ci:` CI/CD changes

### 6. Push and Create PR

```bash
# Push to your fork
git push origin feature/your-feature-name

# Create Pull Request on GitHub
# - Title: feat(scope): clear description
# - Description: explain changes
# - Link issues: Closes #123
```

### 7. Code Review

- Address reviewer feedback
- Update commits if needed
- Push changes (triggers CI automatically)
- Ensure all checks pass

### 8. Merge

Once approved:
```bash
# Merge via GitHub UI
# Select "Squash and merge" or "Create a merge commit"
# Delete feature branch
```

---

## 📝 Pull Request Checklist

- [ ] PR title follows `type(scope): description` format
- [ ] Description explains changes clearly
- [ ] Linked related GitHub issues with `Closes #123`
- [ ] Code follows project style guidelines
- [ ] Tests added/updated with 70%+ coverage
- [ ] Documentation updated if needed
- [ ] No merge conflicts
- [ ] CI checks pass ✅
- [ ] Self-review completed

---

## 🧪 Testing Requirements

### Backend Tests

```bash
# Run all tests
cd backend
pytest

# Run with coverage
pytest --cov=app --cov-report=html

# Run specific test
pytest tests/unit/test_services.py::test_search_products
```

### Frontend Tests

```bash
# Run all tests
cd frontend
npm run test

# Run with coverage
npm run test -- --coverage

# Run specific test
npm run test -- SearchComponent.test.tsx
```

### Types of Tests

1. **Unit Tests** - Test individual functions/components
2. **Integration Tests** - Test component interactions
3. **API Tests** - Test endpoint functionality
4. **E2E Tests** - Test complete user workflows

---

## 📚 Documentation

When adding features, update:
- [ ] Code comments (docstrings)
- [ ] API.md (for API changes)
- [ ] ARCHITECTURE.md (for architecture changes)
- [ ] README.md (if relevant)
- [ ] Type definitions (.ts, type hints in Python)

**Example docstring:**
```python
def search_products(query: str, filters: SearchFilters) -> List[Product]:
    """
    Search products using semantic search with embeddings.
    
    Args:
        query: User search query
        filters: Search filters (category, price, etc.)
    
    Returns:
        List of matching products ranked by relevance
    
    Raises:
        SearchException: If search fails
    """
    pass
```

---

## 🐛 Bug Reports

**Title:** `[BUG] Brief description`

**Include:**
- Clear description of the bug
- Steps to reproduce
- Expected vs actual behavior
- Environment info (Python/Node version, OS)
- Screenshots (if visual)
- Error messages/logs

**Example:**
```markdown
## Description
Search results not loading for queries with special characters.

## Steps to Reproduce
1. Go to search page
2. Enter "@" in search box
3. Press search

## Expected
Results display normally

## Actual
Page crashes with error: "Invalid character"

## Environment
- Python 3.12.0
- FastAPI 0.104.1
- MacOS Sonoma
```

---

## 💡 Feature Requests

**Title:** `[FEATURE] Brief description`

**Include:**
- Clear description of desired feature
- Use case / why it's needed
- Proposed implementation (optional)
- Examples or mockups

**Example:**
```markdown
## Description
Add product comparison feature

## Use Case
Users need to compare specs of multiple products before purchase

## Proposed Solution
- Add "Add to Compare" button on product cards
- Create comparison page showing side-by-side specs
- Show price difference in comparison view

## Example
[mockup image]
```

---

## 🚀 Commit Message Examples

### Good Examples

```bash
feat(search): implement semantic search with embeddings
fix(auth): prevent JWT token replay attacks
test(checkout): add payment processing tests
docs: add API authentication guide
refactor(cache): optimize redis key generation
perf(search): add database query caching
```

### Bad Examples (What to Avoid)

```bash
❌ "fixed stuff"
❌ "WIP"
❌ "updated"
❌ "asdf"
❌ "bug fix"
```

---

## 🔍 Code Review Process

### For Contributors
1. Create PR with clear description
2. Address all feedback comments
3. Request re-review after changes
4. Be patient - reviewers volunteer

### For Reviewers
1. Review code quality and logic
2. Check test coverage
3. Verify documentation updates
4. Run locally if necessary
5. Provide constructive feedback
6. Approve only if confident

---

## 🎓 Getting Help

- **Questions:** Create a GitHub Discussion
- **Issues:** Check existing issues first
- **Documentation:** Read ARCHITECTURE.md and API.md
- **Slack:** [Link to Slack community if available]
- **Email:** support@example.com

---

## 📋 Before Submitting

- [ ] Tests pass locally
- [ ] Code follows style guidelines
- [ ] No console warnings/errors
- [ ] Documentation updated
- [ ] Commit messages are clear
- [ ] No merge conflicts

---

## 🏆 Recognition

Contributors are recognized in:
- GitHub contributors page
- Release notes
- Project documentation

---

## Questions?

- Check existing issues and discussions
- Read ARCHITECTURE.md for system design
- Review existing code for patterns
- Ask in GitHub Discussions

**Thank you for contributing!** 🙏

