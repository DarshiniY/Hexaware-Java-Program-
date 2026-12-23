package com.hospital;

import java.util.ArrayList;

public class Task2Sorting {

    static int selectionSwaps = 0;
    static int quickSwaps = 0;

    public static int compare(Appointment a, Appointment b) {

        if (a.getPriority() != b.getPriority()) {
            return a.getPriority() - b.getPriority();
        }

        return a.getArrivalTime() - b.getArrivalTime();
    }

    public static void selectionSort(
            ArrayList<Appointment> appointments) {

        int n = appointments.size();

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (compare(appointments.get(j),
                        appointments.get(minIndex)) < 0) {

                    minIndex = j;
                }
            }

            if (minIndex != i) {

                Appointment temp = appointments.get(i);

                appointments.set(i, appointments.get(minIndex));
                appointments.set(minIndex, temp);

                selectionSwaps++;
            }
        }
    }

    public static void quickSort(
            ArrayList<Appointment> appointments,
            int low, int high) {

        if (low < high) {

            int pivotIndex = partition(appointments, low, high);

            quickSort(appointments, low, pivotIndex - 1);

            quickSort(appointments, pivotIndex + 1, high);
        }
    }

    public static int partition(
            ArrayList<Appointment> appointments,
            int low, int high) {

        Appointment pivot = appointments.get(high);

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (compare(appointments.get(j), pivot) <= 0) {

                i++;

                if (i != j) {
                    swap(appointments, i, j);
                }
            }
        }

        if (i + 1 != high) {
            swap(appointments, i + 1, high);
        }

        return i + 1;
    }

    public static void swap(
            ArrayList<Appointment> appointments,
            int i, int j) {

        Appointment temp = appointments.get(i);

        appointments.set(i, appointments.get(j));
        appointments.set(j, temp);

        quickSwaps++;
    }

    public static void display(
            ArrayList<Appointment> appointments) {

        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }

    public static void main(String[] args) {

        ArrayList<Appointment> original = new ArrayList<>();

        original.add(new Appointment(
                1, 1001, "Arun", "MEDIUM", 900));

        original.add(new Appointment(
                2, 1002, "Priya", "CRITICAL", 1030));

        original.add(new Appointment(
                3, 1003, "Kumar", "HIGH", 915));

        original.add(new Appointment(
                4, 1004, "Divya", "LOW", 845));

        original.add(new Appointment(
                5, 1005, "Rahul", "CRITICAL", 900));

        original.add(new Appointment(
                6, 1006, "Meena", "HIGH", 1000));

        original.add(new Appointment(
                7, 1007, "Vijay", "MEDIUM", 830));

        original.add(new Appointment(
                8, 1008, "Anu", "LOW", 1100));

        ArrayList<Appointment> selectionList =
                new ArrayList<>(original);

        ArrayList<Appointment> quickList =
                new ArrayList<>(original);

        System.out.println("===== ORIGINAL APPOINTMENTS =====");
        display(original);

        long selectionStart = System.nanoTime();

        selectionSort(selectionList);

        long selectionEnd = System.nanoTime();

        long selectionTime = selectionEnd - selectionStart;

        long quickStart = System.nanoTime();

        quickSort(quickList, 0, quickList.size() - 1);

        long quickEnd = System.nanoTime();

        long quickTime = quickEnd - quickStart;

        System.out.println("\n===== SELECTION SORT RESULT =====");
        display(selectionList);

        System.out.println("Selection Sort Swaps: " + selectionSwaps);
        System.out.println("Selection Sort Time: "
                + selectionTime + " ns");

        System.out.println("\n===== QUICK SORT RESULT =====");
        display(quickList);

        System.out.println("Quick Sort Swaps: " + quickSwaps);
        System.out.println("Quick Sort Time: "
                + quickTime + " ns");

        System.out.println("\n===== PERFORMANCE COMPARISON =====");

        System.out.println("Selection Sort Swaps: " + selectionSwaps);
        System.out.println("Quick Sort Swaps: " + quickSwaps);

        System.out.println("Selection Sort Time: "
                + selectionTime + " ns");

        System.out.println("Quick Sort Time: "
                + quickTime + " ns");
    }
}

// Output:

// ===== ORIGINAL APPOINTMENTS =====
// Appointment ID: 1 | Patient: Arun | Urgency: MEDIUM | Arrival Time: 900
// Appointment ID: 2 | Patient: Priya | Urgency: CRITICAL | Arrival Time: 1030
// Appointment ID: 3 | Patient: Kumar | Urgency: HIGH | Arrival Time: 915
// Appointment ID: 4 | Patient: Divya | Urgency: LOW | Arrival Time: 845
// Appointment ID: 5 | Patient: Rahul | Urgency: CRITICAL | Arrival Time: 900
// Appointment ID: 6 | Patient: Meena | Urgency: HIGH | Arrival Time: 1000
// Appointment ID: 7 | Patient: Vijay | Urgency: MEDIUM | Arrival Time: 830
// Appointment ID: 8 | Patient: Anu | Urgency: LOW | Arrival Time: 1100

// ===== SELECTION SORT RESULT =====
// Appointment ID: 5 | Patient: Rahul | Urgency: CRITICAL | Arrival Time: 900
// Appointment ID: 2 | Patient: Priya | Urgency: CRITICAL | Arrival Time: 1030
// Appointment ID: 3 | Patient: Kumar | Urgency: HIGH | Arrival Time: 915
// Appointment ID: 6 | Patient: Meena | Urgency: HIGH | Arrival Time: 1000
// Appointment ID: 7 | Patient: Vijay | Urgency: MEDIUM | Arrival Time: 830
// Appointment ID: 1 | Patient: Arun | Urgency: MEDIUM | Arrival Time: 900
// Appointment ID: 4 | Patient: Divya | Urgency: LOW | Arrival Time: 845
// Appointment ID: 8 | Patient: Anu | Urgency: LOW | Arrival Time: 1100
// Selection Sort Swaps: 4
// Selection Sort Time: 31600 ns

// ===== QUICK SORT RESULT =====
// Appointment ID: 5 | Patient: Rahul | Urgency: CRITICAL | Arrival Time: 900
// Appointment ID: 2 | Patient: Priya | Urgency: CRITICAL | Arrival Time: 1030
// Appointment ID: 3 | Patient: Kumar | Urgency: HIGH | Arrival Time: 915
// Appointment ID: 6 | Patient: Meena | Urgency: HIGH | Arrival Time: 1000
// Appointment ID: 7 | Patient: Vijay | Urgency: MEDIUM | Arrival Time: 830
// Appointment ID: 1 | Patient: Arun | Urgency: MEDIUM | Arrival Time: 900
// Appointment ID: 4 | Patient: Divya | Urgency: LOW | Arrival Time: 845
// Appointment ID: 8 | Patient: Anu | Urgency: LOW | Arrival Time: 1100
// Quick Sort Swaps: 8
// Quick Sort Time: 20000 ns

// ===== PERFORMANCE COMPARISON =====
// Selection Sort Swaps: 4
// Quick Sort Swaps: 8
// Selection Sort Time: 31600 ns
// Quick Sort Time: 20000 ns
