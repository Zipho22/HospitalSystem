/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;
import java.util.Scanner;
/**
 *
 * @author Student
 */

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        HospitalSystem system = new HospitalSystem();

        int choice = 0;

        while (choice != 12) {

            System.out.println("\n===== HOSPITAL PATIENT SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Allocate Bed");
            System.out.println("7. Release Bed");
            System.out.println("8. Display Beds");
            System.out.println("9. Reports");
            System.out.println("10. Sort by Surname");
            System.out.println("11. Sort by Patient ID");
            System.out.println("12. Exit");

            System.out.print("Enter choice: ");

            if (input.hasNextInt()) {

                choice = input.nextInt();
                input.nextLine();

            } else {

                System.out.println("Please enter a number.");
                input.nextLine();
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient ID: ");
                    String patientID = input.nextLine();

                    System.out.print("Enter name: ");
                    String name = input.nextLine();

                    System.out.print("Enter surname: ");
                    String surname = input.nextLine();

                    System.out.print("Enter age: ");

                    while (!input.hasNextInt()) {

                        System.out.println("Please enter a valid age.");
                        input.nextLine();

                        System.out.print("Enter age: ");
                    }

                    int age = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter gender: ");
                    String gender = input.nextLine();

                    System.out.print("Enter medical condition: ");
                    String medicalCondition = input.nextLine();

                    System.out.println("\nChoose patient type:");
                    System.out.println("1. Inpatient");
                    System.out.println("2. Outpatient");
                    System.out.println("3. Emergency");

                    int type;

                    while (true) {

                        System.out.print("Enter type: ");

                        if (input.hasNextInt()) {

                            type = input.nextInt();
                            input.nextLine();

                            if (type >= 1 && type <= 3) {
                                break;
                            }

                            System.out.println("Please enter 1, 2, or 3.");

                        } else {

                            System.out.println("Please enter a number.");
                            input.nextLine();
                        }
                    }

                    Patient patient;

                    if (type == 1) {

                        System.out.print("Enter ward: ");
                        String ward = input.nextLine();

                        patient = new Inpatient(
                                patientID,
                                name,
                                surname,
                                age,
                                gender,
                                medicalCondition,
                                ward
                        );

                    } else if (type == 2) {

                        patient = new Outpatient(
                                patientID,
                                name,
                                surname,
                                age,
                                gender,
                                medicalCondition
                        );

                    } else {

                        patient = new Emergency(
                                patientID,
                                name,
                                surname,
                                age,
                                gender,
                                medicalCondition
                        );
                    }

                    system.registerPatient(patient);

                    break;

                case 2:

                    System.out.print("Enter Patient ID to search: ");
                    String searchID = input.nextLine();

                    Patient foundPatient = system.findPatient(searchID);

                    if (foundPatient != null) {

                        System.out.println("\nPatient found:");
                        foundPatient.displayDetails();

                    } else {

                        System.out.println("Patient not found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Patient ID to update: ");
                    String updateID = input.nextLine();

                    Patient patientToUpdate = system.findPatient(updateID);

                    if (patientToUpdate == null) {

                        System.out.println("Patient not found.");
                        break;
                    }

                    System.out.print("Enter new name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter new surname: ");
                    String newSurname = input.nextLine();

                    System.out.print("Enter new age: ");

                    while (!input.hasNextInt()) {

                        System.out.println("Please enter a valid age.");
                        input.nextLine();

                        System.out.print("Enter new age: ");
                    }

                    int newAge = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter new gender: ");
                    String newGender = input.nextLine();

                    System.out.print("Enter new medical condition: ");
                    String newMedicalCondition = input.nextLine();

                    boolean updated = system.updatePatient(
                            updateID,
                            newName,
                            newSurname,
                            newAge,
                            newGender,
                            newMedicalCondition
                    );

                    if (updated) {

                        System.out.println("Patient updated successfully.");

                    } else {

                        System.out.println("Patient could not be updated.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Patient ID to delete: ");
                    String deleteID = input.nextLine();

                    Patient patientToDelete = system.findPatient(deleteID);

                    if (patientToDelete == null) {

                        System.out.println("Patient not found.");
                        break;
                    }

                    if (patientToDelete instanceof Inpatient) {

                        Inpatient inpatient = (Inpatient) patientToDelete;

                        if (!inpatient.getBedNumber().equals("")) {

                            system.releaseBed(deleteID);
                        }
                    }

                    boolean deleted = system.deletePatient(deleteID);

                    if (deleted) {

                        System.out.println("Patient deleted successfully.");

                    } else {

                        System.out.println("Patient could not be deleted.");
                    }

                    break;

                case 5:

                    system.displayPatients();
                    break;

                case 6:

                    System.out.print("Enter Patient ID: ");
                    String bedPatientID = input.nextLine();

                    system.allocateBed(bedPatientID);

                    break;

                case 7:

                    System.out.print("Enter Patient ID: ");
                    String releasePatientID = input.nextLine();

                    system.releaseBed(releasePatientID);

                    break;

                case 8:

                    system.displayBeds();
                    break;

                case 9:

                    System.out.println("\n===== HOSPITAL REPORT =====");

                    System.out.println("Total patients: "
                            + system.getTotalPatients());

                    System.out.println("Occupied beds: "
                            + system.getOccupiedBeds());

                    System.out.println("Available beds: "
                            + (20 - system.getOccupiedBeds()));

                    System.out.println("Bed occupancy: "
                            + system.getOccupancyPercentage() + "%");

                    break;

                case 10:

                    system.sortBySurname();

                    System.out.println("Patients sorted by surname.");

                    system.displayPatients();

                    break;

                case 11:

                    system.sortByPatientID();

                    System.out.println("Patients sorted by Patient ID.");

                    system.displayPatients();

                    break;

                case 12:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}