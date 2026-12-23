package com.hospital;

import java.util.ArrayList;

public class HospitalData {

    public static ArrayList<Patient> generatePatients() {

        ArrayList<Patient> patients = new ArrayList<>();

        for (int i = 1; i <= 20000; i++) {

            Patient patient = new Patient(
                10000 + i,
                "Patient" + i
            );

            patients.add(patient);
        }

        return patients;
    }
}