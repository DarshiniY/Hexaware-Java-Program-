package com.retail;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AppointmentScheduler {

    private static List<Appointment> sortByEndTime(
            List<Appointment> appointments) {

        List<Appointment> sorted = new ArrayList<>(appointments);

        sorted.sort(Comparator.comparing(Appointment::getEndTime));

        return sorted;
    }

    private static int findPrevious(List<Appointment> appointments, int index) {
        int low = 0;
        int high = index - 1;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (!appointments.get(mid).getEndTime()
                    .isAfter(appointments.get(index).getStartTime())) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    public static int dynamicProgramming(List<Appointment> appointments) {
        List<Appointment> sorted = sortByEndTime(appointments);

        int n = sorted.size();

        if (n == 0) {
            return 0;
        }

        int[] dp = new int[n];

        dp[0] = 1;

        for (int i = 1; i < n; i++) {
            int include = 1;
            int previous = findPrevious(sorted, i);

            if (previous != -1) {
                include += dp[previous];
            }

            int exclude = dp[i - 1];

            dp[i] = Math.max(include, exclude);
        }

        return dp[n - 1];
    }

    public static int greedy(List<Appointment> appointments) {
        List<Appointment> sorted = sortByEndTime(appointments);

        int count = 0;

        java.time.LocalDateTime lastEnd = null;

        for (Appointment appointment : sorted) {
            if (lastEnd == null ||
                    !appointment.getStartTime().isBefore(lastEnd)) {

                count++;
                lastEnd = appointment.getEndTime();
            }
        }

        return count;
    }
}