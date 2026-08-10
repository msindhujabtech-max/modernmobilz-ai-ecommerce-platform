Hospital Management System - Python Conversion

This repository contains a minimal Python conversion of the original Java-based
Hospital Management System (HMS). It provides a simple Flask-based API, an
in-memory DAO, service layer, domain model and tests.

Quick start (Windows PowerShell):

1. Create a virtual environment and activate it:

```powershell
python -m venv .venv
.\.venv\Scripts\Activate.ps1
```

2. Install dependencies:

```powershell
pip install -r requirements.txt
```

3. Run the app:

```powershell
$env:FLASK_APP = 'hospital_management_system.app'
flask run
```

4. Run tests:

```powershell
pip install pytest
pytest -q
```

Project layout:

- hospital_management_system/  -- Python package
  - app.py                    -- Flask application and endpoints
  - config.py                 -- simple configuration
  - models.py                 -- dataclasses/models
  - dao.py                    -- in-memory data access object
  - service.py                -- business logic and validation
  - exceptions.py             -- custom exceptions
- tests/                      -- pytest unit tests
- requirements.txt            -- Python dependencies

This conversion is intentionally small and focuses on providing a readable
Python structure that maps roughly to the Java layers (entity, dao, service,
exception, config, app). You can extend persistence, authentication and other
features as needed.
