/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package hospital;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */

public class HospitalSystemTest {

    @Test
    public void testRegisterPatient() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Outpatient(
                "P001",
                "John",
                "Smith",
                25,
                "Male",
                "Flu"
        );

        boolean result = system.registerPatient(patient);

        assertTrue(result);
        assertEquals(1, system.getTotalPatients());
    }

    @Test
    public void testFindPatient() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Outpatient(
                "P002",
                "Mary",
                "Jones",
                30,
                "Female",
                "Headache"
        );

        system.registerPatient(patient);

        Patient found = system.findPatient("P002");

        assertNotNull(found);
        assertEquals("P002", found.getPatientID());
        assertEquals("Mary", found.getName());
    }

    @Test
    public void testUpdatePatient() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Outpatient(
                "P003",
                "Peter",
                "Brown",
                40,
                "Male",
                "Fever"
        );

        system.registerPatient(patient);

        boolean result = system.updatePatient(
                "P003",
                "Michael",
                "Brown",
                41,
                "Male",
                "Cold"
        );

        assertTrue(result);

        Patient updated = system.findPatient("P003");

        assertEquals("Michael", updated.getName());
        assertEquals(41, updated.getAge());
        assertEquals("Male", updated.getGender());
        assertEquals("Cold", updated.getMedicalCondition());
    }

    @Test
    public void testDeletePatient() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Outpatient(
                "P004",
                "Sarah",
                "Wilson",
                28,
                "Female",
                "Cough"
        );

        system.registerPatient(patient);

        boolean result = system.deletePatient("P004");

        assertTrue(result);
        assertNull(system.findPatient("P004"));
        assertEquals(0, system.getTotalPatients());
    }

    @Test
    public void testAllocateBed() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Inpatient(
                "P005",
                "David",
                "Taylor",
                50,
                "Male",
                "Pneumonia",
                "Ward 1"
        );

        system.registerPatient(patient);

        boolean result = system.allocateBed("P005");

        assertTrue(result);
        assertEquals(1, system.getOccupiedBeds());

        Inpatient inpatient = (Inpatient) system.findPatient("P005");

        assertNotEquals("", inpatient.getBedNumber());
    }

    @Test
    public void testReleaseBed() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Inpatient(
                "P006",
                "Linda",
                "Miller",
                45,
                "Female",
                "Infection",
                "Ward 1"
        );

        system.registerPatient(patient);

        system.allocateBed("P006");

        boolean result = system.releaseBed("P006");

        assertTrue(result);
        assertEquals(0, system.getOccupiedBeds());

        Inpatient inpatient = (Inpatient) system.findPatient("P006");

        assertEquals("", inpatient.getBedNumber());
    }

    @Test
    public void testDuplicatePatientID() {

        HospitalSystem system = new HospitalSystem();

        Patient patient1 = new Outpatient(
                "P007",
                "James",
                "White",
                35,
                "Male",
                "Back Pain"
        );

        Patient patient2 = new Outpatient(
                "P007",
                "Robert",
                "Green",
                42,
                "Male",
                "Fever"
        );

        assertTrue(system.registerPatient(patient1));

        assertFalse(system.registerPatient(patient2));

        assertEquals(1, system.getTotalPatients());
    }

    @Test
    public void testPatientCannotHaveTwoBeds() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Inpatient(
                "P008",
                "Anna",
                "Davis",
                32,
                "Female",
                "Asthma",
                "Ward 1"
        );

        system.registerPatient(patient);

        assertTrue(system.allocateBed("P008"));

        assertFalse(system.allocateBed("P008"));

        assertEquals(1, system.getOccupiedBeds());
    }

    @Test
    public void testNoBedsAvailable() {

        HospitalSystem system = new HospitalSystem();

        // HospitalSystem has 20 beds.
        for (int i = 1; i <= 20; i++) {

            String id = "BED" + i;

            Patient patient = new Inpatient(
                    id,
                    "Patient",
                    "Test" + i,
                    20,
                    "Male",
                    "Condition",
                    "Ward 1"
            );

            system.registerPatient(patient);

            assertTrue(system.allocateBed(id));
        }

        assertEquals(20, system.getOccupiedBeds());

        // Try to allocate a 21st bed.
        Patient extraPatient = new Inpatient(
                "BED21",
                "Extra",
                "Patient",
                30,
                "Female",
                "Condition",
                "Ward 1"
        );

        system.registerPatient(extraPatient);

        assertFalse(system.allocateBed("BED21"));

        assertEquals(20, system.getOccupiedBeds());
    }

    @Test
    public void testOccupancyPercentage() {

        HospitalSystem system = new HospitalSystem();

        Patient patient = new Inpatient(
                "P009",
                "Tom",
                "Brown",
                55,
                "Male",
                "Diabetes",
                "Ward 2"
        );

        system.registerPatient(patient);
        system.allocateBed("P009");

        assertEquals(5.0, system.getOccupancyPercentage());
    }
}