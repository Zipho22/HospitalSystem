/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/**
 *
 * @author Student
 */
public class HospitalSystem {

    private ArrayList<Patient> patients;
    private String[][] beds;

    public HospitalSystem() {

        patients = new ArrayList<>();

        // 4 rows and 5 columns = 20 beds
        beds = new String[4][5];

        // Make all beds empty
        for (int row = 0; row < 4; row++) {

            for (int column = 0; column < 5; column++) {

                beds[row][column] = "";
            }
        }
    }
    // Register a patient
public boolean registerPatient(Patient patient) {

    // Check if the Patient ID already exists
    if (findPatient(patient.getPatientID()) != null) {

        System.out.println("Patient ID already exists.");
        return false;
    }

    patients.add(patient);

    System.out.println("Patient registered successfully.");

    return true;
    
}
// Find a patient
    public Patient findPatient(String patientID) {

        for (Patient patient : patients) {

            if (patient.getPatientID().equals(patientID)) {

                return patient;
            }
        }

        return null;
    }
    // Display all patients
public void displayPatients() {

    if (patients.isEmpty()) {

        System.out.println("No patients registered.");
        return;
    }

    for (Patient patient : patients) {

        patient.displayDetails();

        System.out.println("--------------------");
    }
}
// Update patient details
public boolean updatePatient(String patientID,
                             String name,
                             String surname,
                             int age,
                             String gender,
                             String medicalCondition) {

    Patient patient = findPatient(patientID);

    if (patient == null) {

        return false;
    }

    patient.setName(name);
    patient.setSurname(surname);
    patient.setAge(age);
    patient.setGender(gender);
    patient.setMedicalCondition(medicalCondition);

    return true;
}

// Delete a patient
public boolean deletePatient(String patientID) {

    Patient patient = findPatient(patientID);

    if (patient == null) {

        return false;
    }

    patients.remove(patient);

    return true;
}
// Allocate a bed to an inpatient
public boolean allocateBed(String patientID) {

    Patient patient = findPatient(patientID);

    if (patient == null) {

        System.out.println("Patient not found.");
        return false;
    }

    if (!(patient instanceof Inpatient)) {

        System.out.println("Only inpatients can be allocated a bed.");
        return false;
    }

    Inpatient inpatient = (Inpatient) patient;

    if (!inpatient.getBedNumber().equals("")) {

        System.out.println("Patient already has a bed.");
        return false;
    }

    // Find an available bed
    for (int row = 0; row < 4; row++) {

        for (int column = 0; column < 5; column++) {

            if (beds[row][column].equals("")) {

                String bedNumber =
                        "B" + ((row * 5) + column + 1);

                beds[row][column] = patientID;

                inpatient.setBedNumber(bedNumber);

                System.out.println("Bed " + bedNumber +
                                   " allocated.");

                return true;
            }
        }
    }

    System.out.println("No beds available.");

    return false;
}
// Release a bed
public boolean releaseBed(String patientID) {

    Patient patient = findPatient(patientID);

    if (patient == null) {

        System.out.println("Patient not found.");
        return false;
    }

    if (!(patient instanceof Inpatient)) {

        System.out.println("Patient is not an inpatient.");
        return false;
    }

    Inpatient inpatient = (Inpatient) patient;

    String bedNumber = inpatient.getBedNumber();

    if (bedNumber.equals("")) {

        System.out.println("Patient does not have a bed.");
        return false;
    }

    // Get the bed number without the B
    int number = Integer.parseInt(bedNumber.substring(1));

    // Find the row and column
    int row = (number - 1) / 5;
    int column = (number - 1) % 5;

    // Make the bed available
    beds[row][column] = "";

    // Remove the bed from the patient
    inpatient.setBedNumber("");

    System.out.println("Bed released successfully.");

    return true;
}
// Display all beds
public void displayBeds() {

    System.out.println("\nHospital Bed Layout");

    for (int row = 0; row < 4; row++) {

        for (int column = 0; column < 5; column++) {

            String bedNumber =
                    "B" + ((row * 5) + column + 1);

            if (beds[row][column].equals("")) {

                System.out.print(bedNumber + ": Available\t");

            } else {

                System.out.print(bedNumber + ": Occupied\t");
            }
        }

        System.out.println();
    }
}
// Get total number of patients
public int getTotalPatients() {

    return patients.size();
}
// Get total number of occupied beds
public int getOccupiedBeds() {

    int count = 0;

    for (int row = 0; row < 4; row++) {

        for (int column = 0; column < 5; column++) {

            if (!beds[row][column].equals("")) {

                count++;
            }
        }
    }

    return count;
}
// Calculate bed occupancy percentage
public double getOccupancyPercentage() {

    return (getOccupiedBeds() / 20.0) * 100;
}
// Sort patients by surname
public void sortBySurname() {

    Collections.sort(patients,
            Comparator.comparing(Patient::getSurname));
}

// Sort patients by Patient ID
public void sortByPatientID() {

    Collections.sort(patients,
            Comparator.comparing(Patient::getPatientID));
}
}


