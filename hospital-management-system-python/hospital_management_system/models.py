"""Domain models for HMS."""

from dataclasses import dataclass, field
from typing import Optional
import uuid


@dataclass
class Patient:
    id: str = field(default_factory=lambda: str(uuid.uuid4()))
    name: str = ""
    age: Optional[int] = None
    ailment: Optional[str] = None
