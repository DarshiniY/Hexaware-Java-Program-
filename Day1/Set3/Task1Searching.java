package com.hospital;

import java.util.ArrayList;

public class Task1Searching {

    static long linearComparisons = 0;
    static long binaryComparisons = 0;

    public static Patient linearSearch(
            ArrayList<Patient> patients, int targetId) {

        for (int i = 0; i < patients.size(); i++) {

            linearComparisons++;

            if (patients.get(i).getPatientId() == targetId) {
                return patients.get(i);
            }
        }

        return null;
    }

    public static Patient binarySearch(
            ArrayList<Patient> patients, int targetId) {

        int low = 0;
        int high = patients.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            binaryComparisons++;

            int currentId = patients.get(mid).getPatientId();

            if (currentId == targetId) {
                return patients.get(mid);
            }

            if (targetId < currentId) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        ArrayList<Patient> patients =
                HospitalData.generatePatients();

        int totalLookups = 1000;

        int linearFound = 0;
        int binaryFound = 0;

        int[] searchIds = new int[totalLookups];

        for (int i = 0; i < totalLookups; i++) {

            searchIds[i] = 10001 + (i * 20);
        }

        long linearStart = System.nanoTime();

        for (int id : searchIds) {

            Patient result = linearSearch(patients, id);

            if (result != null) {
                linearFound++;
            }
        }

        long linearEnd = System.nanoTime();

        long binaryStart = System.nanoTime();

        for (int id : searchIds) {

            Patient result = binarySearch(patients, id);

            if (result != null) {
                binaryFound++;
            }
        }

        long binaryEnd = System.nanoTime();

        long linearTime = linearEnd - linearStart;
        long binaryTime = binaryEnd - binaryStart;

        System.out.println("===== HOSPITAL PATIENT SEARCH =====");

        System.out.println("Total Patients: " + patients.size());
        System.out.println("Total Lookups: " + totalLookups);

        System.out.println("\n----- LINEAR SEARCH -----");

        System.out.println("Patients Found: " + linearFound);
        System.out.println("Total Comparisons: " + linearComparisons);
        System.out.println("Execution Time: " + linearTime + " ns");

        System.out.println("\n----- BINARY SEARCH -----");

        System.out.println("Patients Found: " + binaryFound);
        System.out.println("Total Comparisons: " + binaryComparisons);
        System.out.println("Execution Time: " + binaryTime + " ns");

        System.out.println("\n----- COMPARISON -----");

        System.out.println("Linear Search Time: " + linearTime + " ns");
        System.out.println("Binary Search Time: " + binaryTime + " ns");

        if (binaryTime < linearTime) {
            System.out.println("Binary Search is faster in this run.");
        } else {
            System.out.println("Linear Search is faster in this run.");
        }
    }
}

// Output:

// ===== HOSPITAL PATIENT SEARCH =====
// Total Patients: 20000
// Total Lookups: 1000

// ----- LINEAR SEARCH -----
// Patients Found: 1000
// Total Comparisons: 9991000
// Execution Time: 24714000 ns

// ----- BINARY SEARCH -----
// Patients Found: 1000
// Total Comparisons: 13397
// Execution Time: 774400 ns

// ----- COMPARISON -----
// Linear Search Time: 24714000 ns
// Binary Search Time: 774400 ns
// Binary Search is faster in this run.
