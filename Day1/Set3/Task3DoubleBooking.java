package com.hospital;

import java.util.HashSet;

public class Task3DoubleBooking {

    public static void detectDuplicates() {

        HashSet<String> bookingSet = new HashSet<>();

        int[] appointmentIds = {
            101, 102, 103, 104, 105, 106, 107
        };

        int[] patientIds = {
            1001, 1002, 1001, 1003, 1001, 1004, 1002
        };

        int[] doctorIds = {
            501, 502, 501, 503, 501, 502, 502
        };

        String[] dates = {
            "2026-12-22",
            "2026-12-22",
            "2026-12-22",
            "2026-12-22",
            "2026-12-22",
            "2026-12-22",
            "2026-12-22"
        };

        String[] slots = {
            "09:00",
            "09:00",
            "09:00",
            "10:00",
            "11:00",
            "09:00",
            "09:00"
        };

        int duplicateCount = 0;

        System.out.println("===== HOSPITAL APPOINTMENT CHECK =====");

        for (int i = 0; i < appointmentIds.length; i++) {

            String key = patientIds[i] + "-"
                    + doctorIds[i] + "-"
                    + dates[i] + "-"
                    + slots[i];

            if (!bookingSet.add(key)) {

                System.out.println(
                    "DOUBLE BOOKING DETECTED!"
                );

                System.out.println(
                    "Appointment ID: " + appointmentIds[i]
                );

                System.out.println(
                    "Patient ID: " + patientIds[i]
                );

                System.out.println(
                    "Doctor ID: " + doctorIds[i]
                );

                System.out.println(
                    "Date: " + dates[i]
                );

                System.out.println(
                    "Slot: " + slots[i]
                );

                System.out.println("-----------------------------");

                duplicateCount++;

            } else {

                System.out.println(
                    "Appointment " + appointmentIds[i]
                    + " accepted."
                );
            }
        }

        System.out.println("\nTotal Appointments: "
                + appointmentIds.length);

        System.out.println("Duplicate Bookings: "
                + duplicateCount);

        System.out.println("Unique Bookings: "
                + bookingSet.size());
    }

    public static void main(String[] args) {

        detectDuplicates();
    }
}

// Output:

// ===== HOSPITAL APPOINTMENT CHECK =====
// Appointment 101 accepted.
// Appointment 102 accepted.
// DOUBLE BOOKING DETECTED!
// Appointment ID: 103
// Patient ID: 1001
// Doctor ID: 501
// Date: 2026-12-22
// Slot: 09:00
// -----------------------------
// Appointment 104 accepted.
// Appointment 105 accepted.
// Appointment 106 accepted.
// DOUBLE BOOKING DETECTED!
// Appointment ID: 107
// Patient ID: 1002
// Doctor ID: 502
// Date: 2026-12-22
// Slot: 09:00
// -----------------------------

// Total Appointments: 7
// Duplicate Bookings: 2
// Unique Bookings: 5
