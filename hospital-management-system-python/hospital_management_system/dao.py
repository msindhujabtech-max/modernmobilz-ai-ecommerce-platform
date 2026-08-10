"""In-memory DAO for Patient entities."""

from typing import Dict, List
from .models import Patient
from .exceptions import PatientNotFound


class PatientDAO:
    """Simple in-memory DAO. Not thread-safe; intended for example/testing."""

    def __init__(self):
        self._store: Dict[str, Patient] = {}

    def create(self, patient: Patient) -> Patient:
        self._store[patient.id] = patient
        return patient

    def get(self, patient_id: str) -> Patient:
        try:
            return self._store[patient_id]
        except KeyError:
            raise PatientNotFound(f"Patient {patient_id} not found")

    def list_all(self) -> List[Patient]:
        return list(self._store.values())

    def delete(self, patient_id: str) -> None:
        if patient_id in self._store:
            del self._store[patient_id]
        else:
            raise PatientNotFound(f"Patient {patient_id} not found")
