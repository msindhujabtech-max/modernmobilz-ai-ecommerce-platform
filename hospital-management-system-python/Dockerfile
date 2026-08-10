FROM python:3.11-slim

WORKDIR /app

# Install runtime/test dependencies
COPY requirements.txt ./
RUN pip install --no-cache-dir -r requirements.txt pytest

# Copy project
COPY . /app

ENV PYTHONPATH=/app

# Default command runs tests
CMD ["pytest", "-q"]
