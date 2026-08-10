#!/usr/bin/env python
"""Example: How to add a new patient via Python code"""

from hospital_management_system.dao import PatientDAO
from hospital_management_system.service import PatientService

# Step 1: Create DAO and Service instances
dao = PatientDAO()
service = PatientService(dao)

# Step 2: Create a new patient using the service
patient = service.create_patient(
    name="John Doe",
    age=35,
    ailment="Broken Arm"
)

print("✅ Patient Created Successfully!")
print(f"   Patient ID: {patient.id}")
print(f"   Name: {patient.name}")
print(f"   Age: {patient.age}")
print(f"   Ailment: {patient.ailment}")
print()

# Step 3: Verify it was stored by retrieving it
retrieved = service.get_patient(patient.id)
print("✅ Patient Retrieved from Storage!")
print(f"   Name: {retrieved.name}")
print(f"   Age: {retrieved.age}")
print(f"   Ailment: {retrieved.ailment}")
print()

# Step 4: List all patients
all_patients = service.list_patients()
print(f"✅ Total Patients in System: {len(all_patients)}")
for p in all_patients:
    print(f"   - {p.name} (ID: {p.id})")
