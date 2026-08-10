"""Custom exceptions for HMS."""


class PatientException(Exception):
    pass


class PatientNotFound(PatientException):
    pass


class InvalidPatient(PatientException):
    pass
