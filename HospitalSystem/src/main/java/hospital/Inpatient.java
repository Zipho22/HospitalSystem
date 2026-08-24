/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;

/**
 *
 * @author Student
 */

public class Inpatient extends Patient {

    private String ward;
    private String bedNumber;

    public Inpatient(String patientID, String name, String surname,
                     int age, String gender, String medicalCondition,
                     String ward) {

        super(patientID, name, surname, age, gender,
              medicalCondition, PatientCategory.INPATIENT);

        this.ward = ward;
        this.bedNumber = "";
    }

    public String getWard() {
        return ward;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Ward: " + ward);
        System.out.println("Bed: " + bedNumber);
    }
}