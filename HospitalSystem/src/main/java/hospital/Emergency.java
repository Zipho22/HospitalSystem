/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital;

/**
 *
 * @author Student
 */

public class Emergency extends Patient {

    public Emergency(String patientID, String name, String surname,
                     int age, String gender, String medicalCondition) {

        super(patientID, name, surname, age, gender,
              medicalCondition, PatientCategory.EMERGENCY);
    }
}

