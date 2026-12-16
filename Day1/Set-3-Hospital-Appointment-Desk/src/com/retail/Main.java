package com.retail;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("HOSPITAL APPOINTMENT DESK");
            System.out.println("----------------------------------");

            System.out.println("\nTASK 1: PATIENT SEARCHING");

            List<Patient> patients = new ArrayList<>();

            for (int i = 1; i <= 20000; i++) {
                patients.add(new Patient(i, "Patient" + i));
            }

            int lookups = 1000;

            for (int i = 0; i < 100; i++) {
                AppointmentManager.binarySearch(patients, 15000);
                AppointmentManager.linearSearch(patients, 15000);
            }

            long linearStart = System.nanoTime();

            for (int i = 0; i < lookups; i++) {
                AppointmentManager.linearSearch(patients, 10000 + i);
            }

            long linearEnd = System.nanoTime();

            long binaryStart = System.nanoTime();

            for (int i = 0; i < lookups; i++) {
                AppointmentManager.binarySearch(patients, 10000 + i);
            }

            long binaryEnd = System.nanoTime();

            System.out.println("Total patient records: " + patients.size());
            System.out.println("Total lookups: " + lookups);
            System.out.println("Linear search time: "
                    + (linearEnd - linearStart) / 1000000.0 + " ms");
            System.out.println("Binary search time: "
                    + (binaryEnd - binaryStart) / 1000000.0 + " ms");

            System.out.println("Linear search complexity: O(n)");
            System.out.println("Binary search complexity: O(log n)");

            System.out.println("\nTASK 2: SORTING APPOINTMENTS");

            List<Appointment> appointments =
                    AppointmentManager.loadAppointments("appointments.csv");

            if (appointments.isEmpty()) {
                System.out.println("No appointments loaded. Check appointments.csv.");
                return;
            }

            List<Appointment> selectionList =
                    new ArrayList<>(appointments);

            List<Appointment> quickList =
                    new ArrayList<>(appointments);

            long selectionStart = System.nanoTime();

            long selectionSwaps =
                    AppointmentManager.selectionSort(selectionList);

            long selectionEnd = System.nanoTime();

            long quickStart = System.nanoTime();

            long quickSwaps =
                    AppointmentManager.quickSort(quickList);

            long quickEnd = System.nanoTime();

            System.out.println("\nSelection Sort Result:");

            for (Appointment a : selectionList) {
                System.out.println(a);
            }

            System.out.println("Selection Sort swaps: " + selectionSwaps);
            System.out.println("Selection Sort time: "
                    + (selectionEnd - selectionStart) / 1000000.0 + " ms");

            System.out.println("\nQuick Sort Result:");

            for (Appointment a : quickList) {
                System.out.println(a);
            }

            System.out.println("Quick Sort swaps: " + quickSwaps);
            System.out.println("Quick Sort time: "
                    + (quickEnd - quickStart) / 1000000.0 + " ms");

            System.out.println("\nTASK 3: DOUBLE BOOKING DETECTION");

            List<String> duplicates =
                    AppointmentManager.detectDoubleBookings(appointments);

            if (duplicates.isEmpty()) {
                System.out.println("No double bookings found.");
            } else {
                for (String duplicate : duplicates) {
                    System.out.println(duplicate);
                }
            }

            System.out.println("\nTASK 4: QUEUE AND STACK");

            MyQueue<String> walkInQueue = new MyQueue<>(10);

            walkInQueue.enqueue("Patient P101");
            walkInQueue.enqueue("Patient P102");
            walkInQueue.enqueue("Patient P103");

            System.out.println("Walk-in token order:");

            while (!walkInQueue.isEmpty()) {
                System.out.println(walkInQueue.dequeue());
            }

            MyStack<String> recentPatients = new MyStack<>(10);

            recentPatients.push("Patient P101");
            recentPatients.push("Patient P102");
            recentPatients.push("Patient P103");

            System.out.println("Recently viewed patient:");

            if (!recentPatients.isEmpty()) {
                System.out.println(recentPatients.pop());
            }

            System.out.println("\nTASK 5: APPOINTMENT SCHEDULING");

            int dpResult =
                    AppointmentScheduler.dynamicProgramming(appointments);

            int greedyResult =
                    AppointmentScheduler.greedy(appointments);

            System.out.println("Maximum appointments using DP: " + dpResult);
            System.out.println("Maximum appointments using Greedy: "
                    + greedyResult);

        } catch (IOException e) {
            System.out.println("Error reading appointments.csv: "
                    + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}