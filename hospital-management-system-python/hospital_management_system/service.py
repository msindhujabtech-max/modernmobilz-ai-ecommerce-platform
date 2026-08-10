"""Service layer containing business logic and validation."""

from .dao import PatientDAO
from .models import Patient
from .exceptions import InvalidPatient, PatientNotFound
from typing import List


class PatientService:
    def __init__(self, dao: PatientDAO):
        self.dao = dao

    def create_patient(self, name: str, age: int = None, ailment: str = None) -> Patient:
        if not name or not name.strip():
            raise InvalidPatient("Patient name is required")
        if age is not None and (age < 0 or age > 130):
            raise InvalidPatient("Patient age is invalid")
        patient = Patient(name=name.strip(), age=age, ailment=ailment)
        return self.dao.create(patient)

    def get_patient(self, patient_id: str) -> Patient:
        try:
            return self.dao.get(patient_id)
        except PatientNotFound:
            raise

    def list_patients(self) -> List[Patient]:
        return self.dao.list_all()

    def delete_patient(self, patient_id: str) -> None:
        return self.dao.delete(patient_id)
