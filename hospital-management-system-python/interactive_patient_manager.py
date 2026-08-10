#!/usr/bin/env python
"""Interactive Patient Management - Add Patients Interactively"""

from hospital_management_system.dao import PatientDAO
from hospital_management_system.service import PatientService
from hospital_management_system.exceptions import InvalidPatient

def get_valid_age():
    """Prompt for and validate age input"""
    while True:
        try:
            age_input = input("Enter Patient Age (0-130): ").strip()
            if age_input == "":
                return None  # Optional field
            age = int(age_input)
            if age < 0 or age > 130:
                print("❌ Invalid age! Please enter a number between 0 and 130.")
                continue
            return age
        except ValueError:
            print("❌ Invalid input! Please enter a valid number.")
            continue

def add_patient_interactive(service):
    """Interactively collect patient details and add to system"""
    print("\n" + "="*60)
    print("ADD NEW PATIENT")
    print("="*60)
    
    try:
        # Get patient name
        while True:
            name = input("Enter Patient Name: ").strip()
            if name:
                break
            print("❌ Name cannot be empty!")
        
        # Get patient age (optional)
        age = get_valid_age()
        
        # Get ailment (optional)
        ailment = input("Enter Patient Ailment (optional): ").strip()
        if not ailment:
            ailment = None
        
        # Create patient via service
        patient = service.create_patient(
            name=name,
            age=age,
            ailment=ailment
        )
        
        print("\n✅ PATIENT ADDED SUCCESSFULLY!")
        print(f"   Patient ID: {patient.id}")
        print(f"   Name: {patient.name}")
        print(f"   Age: {patient.age if patient.age else 'Not specified'}")
        print(f"   Ailment: {patient.ailment if patient.ailment else 'None'}")
        print()
        
        return patient
        
    except InvalidPatient as e:
        print(f"\n❌ Error: {e}")
        return None

def view_all_patients(service):
    """Display all patients in the system"""
    patients = service.list_patients()
    
    if not patients:
        print("\n📋 No patients found in the system.\n")
        return
    
    print("\n" + "="*60)
    print(f"ALL PATIENTS ({len(patients)} total)")
    print("="*60)
    for i, p in enumerate(patients, 1):
        print(f"\n{i}. {p.name}")
        print(f"   ID: {p.id}")
        print(f"   Age: {p.age if p.age else 'Not specified'}")
        print(f"   Ailment: {p.ailment if p.ailment else 'None'}")
    print()

def main():
    """Main interactive menu"""
    dao = PatientDAO()
    service = PatientService(dao)
    
    print("\n" + "="*60)
    print("HOSPITAL MANAGEMENT SYSTEM - PYTHON")
    print("="*60)
    
    while True:
        print("\n--- MAIN MENU ---")
        print("1. Add New Patient")
        print("2. View All Patients")
        print("3. Exit")
        
        choice = input("\nSelect an option (1-3): ").strip()
        
        if choice == "1":
            add_patient_interactive(service)
        elif choice == "2":
            view_all_patients(service)
        elif choice == "3":
            print("\n👋 Goodbye!\n")
            break
        else:
            print("❌ Invalid choice! Please enter 1, 2, or 3.")

if __name__ == "__main__":
    main()
