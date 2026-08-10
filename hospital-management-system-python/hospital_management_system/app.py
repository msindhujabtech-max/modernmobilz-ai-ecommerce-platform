"""Flask application for HMS."""

from flask import Flask, jsonify, request
from .config import Config
from .dao import PatientDAO
from .service import PatientService
from .exceptions import PatientNotFound, InvalidPatient


def create_app(config_object=Config):
    app = Flask(__name__)
    app.config.from_object(config_object)

    dao = PatientDAO()
    service = PatientService(dao)


    @app.errorhandler(PatientNotFound)
    def handle_not_found(e):
        return jsonify({"error": str(e)}), 404


    @app.errorhandler(InvalidPatient)
    def handle_invalid(e):
        return jsonify({"error": str(e)}), 400


    @app.route("/patients", methods=["GET"])
    def list_patients():
        patients = service.list_patients()
        return jsonify([p.__dict__ for p in patients])


    @app.route("/patients", methods=["POST"])
    def create_patient():
        data = request.get_json() or {}
        patient = service.create_patient(
            name=data.get("name"), age=data.get("age"), ailment=data.get("ailment")
        )
        return jsonify(patient.__dict__), 201


    @app.route("/patients/<patient_id>", methods=["GET"])
    def get_patient(patient_id):
        patient = service.get_patient(patient_id)
        return jsonify(patient.__dict__)


    @app.route("/patients/<patient_id>", methods=["DELETE"])
    def delete_patient(patient_id):
        service.delete_patient(patient_id)
        return "", 204

    return app


if __name__ == "__main__":
    create_app().run()
