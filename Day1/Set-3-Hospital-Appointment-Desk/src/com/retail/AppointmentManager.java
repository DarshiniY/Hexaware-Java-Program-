package com.retail;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AppointmentManager {

    public static List<Appointment> loadAppointments(String filename)
            throws IOException {

        List<Appointment> appointments = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 7) {
                    continue;
                }

                appointments.add(new Appointment(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        Integer.parseInt(data[3].trim()),
                        LocalDateTime.parse(data[4].trim()),
                        LocalDateTime.parse(data[5].trim()),
                        LocalDateTime.parse(data[6].trim())
                ));
            }
        }

        return appointments;
    }

    public static Patient linearSearch(List<Patient> patients, int target) {
        for (Patient patient : patients) {
            if (patient.getPatientId() == target) {
                return patient;
            }
        }

        return null;
    }

    public static Patient binarySearch(List<Patient> patients, int target) {
        int low = 0;
        int high = patients.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int id = patients.get(mid).getPatientId();

            if (id == target) {
                return patients.get(mid);
            } else if (id < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    private static int compareAppointments(Appointment a, Appointment b) {
        if (a.getUrgency() != b.getUrgency()) {
            return Integer.compare(a.getUrgency(), b.getUrgency());
        }

        return a.getArrivalTime().compareTo(b.getArrivalTime());
    }

    public static long selectionSort(List<Appointment> appointments) {
        long swaps = 0;

        for (int i = 0; i < appointments.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < appointments.size(); j++) {
                if (compareAppointments(
                        appointments.get(j), appointments.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                Appointment temp = appointments.get(i);
                appointments.set(i, appointments.get(minIndex));
                appointments.set(minIndex, temp);
                swaps++;
            }
        }

        return swaps;
    }

    public static long quickSort(List<Appointment> appointments) {
        long[] swaps = {0};

        quickSort(appointments, 0, appointments.size() - 1, swaps);

        return swaps[0];
    }

    private static void quickSort(List<Appointment> appointments,
            int low, int high, long[] swaps) {

        if (low < high) {
            int pivot = partition(appointments, low, high, swaps);

            quickSort(appointments, low, pivot - 1, swaps);
            quickSort(appointments, pivot + 1, high, swaps);
        }
    }

    private static int partition(List<Appointment> appointments,
            int low, int high, long[] swaps) {

        Appointment pivot = appointments.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compareAppointments(appointments.get(j), pivot) <= 0) {
                i++;

                if (i != j) {
                    swap(appointments, i, j);
                    swaps[0]++;
                }
            }
        }

        if (i + 1 != high) {
            swap(appointments, i + 1, high);
            swaps[0]++;
        }

        return i + 1;
    }

    private static void swap(List<Appointment> appointments, int i, int j) {
        Appointment temp = appointments.get(i);
        appointments.set(i, appointments.get(j));
        appointments.set(j, temp);
    }

    public static List<String> detectDoubleBookings(
            List<Appointment> appointments) {

        Set<String> bookedSlots = new HashSet<>();
        List<String> duplicates = new ArrayList<>();

        for (Appointment appointment : appointments) {
            String key = appointment.getPatientId() + "|"
                    + appointment.getStartTime();

            if (!bookedSlots.add(key)) {
                duplicates.add(appointment.getAppointmentId()
                        + " - Patient " + appointment.getPatientId()
                        + " is already booked at " + appointment.getStartTime());
            }
        }

        return duplicates;
    }
}