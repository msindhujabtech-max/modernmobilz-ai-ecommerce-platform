#!/usr/bin/env python
"""Demo: Simulating interactive patient entry"""

from hospital_management_system.dao import PatientDAO
from hospital_management_system.service import PatientService

def demo_add_patients():
    """Demo: Add multiple patients with user input simulation"""
    dao = PatientDAO()
    service = PatientService(dao)
    
    print("\n" + "="*60)
    print("DEMO: Adding Patients Interactively")
    print("="*60)
    
    # Simulated patient data
    patients_data = [
        {"name": "John Doe", "age": 35, "ailment": "Broken Arm"},
        {"name": "Jane Smith", "age": 28, "ailment": "Flu"},
        {"name": "Bob Johnson", "age": 65, "ailment": "Diabetes"},
    ]
    
    for i, data in enumerate(patients_data, 1):
        print(f"\n--- Adding Patient {i} ---")
        print(f"Name: {data['name']}")
        print(f"Age: {data['age']}")
        print(f"Ailment: {data['ailment']}")
        
        patient = service.create_patient(
            name=data['name'],
            age=data['age'],
            ailment=data['ailment']
        )
        
        print(f"✅ Patient added with ID: {patient.id}")
    
    # Display all patients
    print("\n" + "="*60)
    print("ALL PATIENTS IN SYSTEM")
    print("="*60)
    
    all_patients = service.list_patients()
    for i, p in enumerate(all_patients, 1):
        print(f"\n{i}. {p.name}")
        print(f"   ID: {p.id}")
        print(f"   Age: {p.age}")
        print(f"   Ailment: {p.ailment}")
    
    print(f"\n✅ Total: {len(all_patients)} patients in system\n")

if __name__ == "__main__":
    demo_add_patients()
