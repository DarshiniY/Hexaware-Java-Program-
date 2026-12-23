
package com.hospital;

import java.util.Arrays;
import java.util.Comparator;

public class Task5AppointmentDP {

    static class Slot {

        int appointmentId;
        String patientName;
        int start;
        int end;

        Slot(int appointmentId, String patientName,
             int start, int end) {

            this.appointmentId = appointmentId;
            this.patientName = patientName;
            this.start = start;
            this.end = end;
        }

        int duration() {
            return end - start;
        }

        @Override
        public String toString() {

            return "Appointment " + appointmentId
                    + " | Patient: " + patientName
                    + " | " + formatTime(start)
                    + " - " + formatTime(end)
                    + " | Duration: " + duration() + " minutes";
        }
    }

    public static String formatTime(int minutes) {

        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;

        return String.format("%02d:%02d",
                hours, remainingMinutes);
    }

    public static void sortByEndTime(Slot[] slots) {

        Arrays.sort(slots, Comparator.comparingInt(
                slot -> slot.end));
    }

    public static int findPrevious(Slot[] slots, int index) {

        int low = 0;
        int high = index - 1;
        int answer = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (slots[mid].end <= slots[index].start) {

                answer = mid;
                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return answer;
    }

    public static Slot[] dynamicProgramming(Slot[] slots) {

        int n = slots.length;

        int[] dp = new int[n + 1];

        int[] previous = new int[n];

        for (int i = 0; i < n; i++) {

            previous[i] = findPrevious(slots, i);
        }

        for (int i = 1; i <= n; i++) {

            int include = 1 + dp[previous[i - 1] + 1];

            int exclude = dp[i - 1];

            dp[i] = Math.max(include, exclude);
        }

        Slot[] selected = new Slot[n];

        int count = 0;
        int i = n;

        while (i > 0) {

            int include = 1 + dp[previous[i - 1] + 1];

            if (include > dp[i - 1]) {

                selected[count] = slots[i - 1];
                count++;

                i = previous[i - 1] + 1;

            } else {

                i--;
            }
        }

        Slot[] result = new Slot[count];

        for (int j = 0; j < count; j++) {

            result[j] = selected[count - 1 - j];
        }

        System.out.println("\nDP Table:");

        for (int j = 0; j <= n; j++) {
            System.out.print(dp[j] + " ");
        }

        System.out.println();

        return result;
    }

    public static Slot[] greedy(Slot[] slots) {

        Slot[] selected = new Slot[slots.length];

        int count = 0;
        int lastEndTime = -1;

        for (int i = 0; i < slots.length; i++) {

            if (slots[i].start >= lastEndTime) {

                selected[count] = slots[i];
                count++;

                lastEndTime = slots[i].end;
            }
        }

        return Arrays.copyOf(selected, count);
    }

    public static void displaySelected(
            String method, Slot[] selected) {

        System.out.println("\n===== " + method + " RESULT =====");

        for (Slot slot : selected) {

            System.out.println(slot);
        }

        System.out.println(
                "Maximum Appointments: " + selected.length
        );
    }

    public static void main(String[] args) {

        Slot[] appointments = {

            new Slot(1, "Arun", 540, 600),
            new Slot(2, "Priya", 570, 660),
            new Slot(3, "Kumar", 600, 630),
            new Slot(4, "Divya", 630, 720),
            new Slot(5, "Rahul", 660, 690),
            new Slot(6, "Meena", 720, 780),
            new Slot(7, "Vijay", 540, 750),
            new Slot(8, "Anu", 690, 720)
        };

        System.out.println(
                "===== ORIGINAL APPOINTMENTS ====="
        );

        for (Slot slot : appointments) {
            System.out.println(slot);
        }

        sortByEndTime(appointments);

        System.out.println(
                "\n===== APPOINTMENTS SORTED BY END TIME ====="
        );

        for (Slot slot : appointments) {
            System.out.println(slot);
        }

        long dpStart = System.nanoTime();

        Slot[] dpResult = dynamicProgramming(appointments);

        long dpEnd = System.nanoTime();

        long dpTime = dpEnd - dpStart;

        long greedyStart = System.nanoTime();

        Slot[] greedyResult = greedy(appointments);

        long greedyEnd = System.nanoTime();

        long greedyTime = greedyEnd - greedyStart;

        displaySelected("DYNAMIC PROGRAMMING", dpResult);

        displaySelected("GREEDY ALGORITHM", greedyResult);

        System.out.println("\n===== PERFORMANCE COMPARISON =====");

        System.out.println(
                "DP Maximum Appointments: " + dpResult.length
        );

        System.out.println(
                "Greedy Maximum Appointments: " + greedyResult.length
        );

        System.out.println(
                "DP Execution Time: " + dpTime + " ns"
        );

        System.out.println(
                "Greedy Execution Time: " + greedyTime + " ns"
        );

        if (dpResult.length == greedyResult.length) {

            System.out.println(
                    "Both algorithms found the same maximum count."
            );

        } else {

            System.out.println(
                    "The algorithms produced different appointment counts."
            );
        }
    }
}
