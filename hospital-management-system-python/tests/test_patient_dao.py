import pytest

from hospital_management_system.dao import PatientDAO
from hospital_management_system.models import Patient
from hospital_management_system.exceptions import PatientNotFound


def test_create_and_get_patient():
    dao = PatientDAO()
    p = Patient(name="Alice", age=30, ailment="Flu")
    dao.create(p)
    fetched = dao.get(p.id)
    assert fetched.id == p.id
    assert fetched.name == "Alice"


def test_get_missing_raises():
    dao = PatientDAO()
    with pytest.raises(PatientNotFound):
        dao.get("does-not-exist")


def test_delete_patient():
    dao = PatientDAO()
    p = Patient(name="Bob")
    dao.create(p)
    dao.delete(p.id)
    with pytest.raises(PatientNotFound):
        dao.get(p.id)
