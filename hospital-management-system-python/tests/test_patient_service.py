import pytest

from hospital_management_system.dao import PatientDAO
from hospital_management_system.service import PatientService
from hospital_management_system.exceptions import InvalidPatient, PatientNotFound


def test_create_patient_validation():
    dao = PatientDAO()
    service = PatientService(dao)
    with pytest.raises(InvalidPatient):
        service.create_patient(name="  ")
    with pytest.raises(InvalidPatient):
        service.create_patient(name="John", age=-5)


def test_create_and_get():
    dao = PatientDAO()
    service = PatientService(dao)
    p = service.create_patient(name="Eve", age=25)
    fetched = service.get_patient(p.id)
    assert fetched.name == "Eve"


def test_delete_nonexistent_raises():
    dao = PatientDAO()
    service = PatientService(dao)
    with pytest.raises(PatientNotFound):
        service.delete_patient("nope")
