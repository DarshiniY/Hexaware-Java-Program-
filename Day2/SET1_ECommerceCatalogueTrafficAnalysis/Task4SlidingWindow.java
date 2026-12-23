package com.ecommerce;

public class Task4SlidingWindow {

    public static void main(String[] args) {

        int[] requests = {
            120, 150, 180, 200, 250, 300,
            450, 500, 600, 700, 650, 550,
            400, 350, 300, 250, 200, 180,
            220, 300, 450, 500, 400, 250
        };

        int windowSize = 3;

        int currentSum = 0;

        for (int i = 0; i < windowSize; i++) {
            currentSum += requests[i];
        }

        int maximumSum = currentSum;

        int busiestStart = 0;

        for (int i = windowSize; i < requests.length; i++) {

            currentSum = currentSum - requests[i - windowSize];

            currentSum = currentSum + requests[i];

            if (currentSum > maximumSum) {

                maximumSum = currentSum;

                busiestStart = i - windowSize + 1;
            }
        }

        int busiestEnd = busiestStart + windowSize - 1;

        System.out.println("===== TRAFFIC ANALYSIS =====");

        System.out.println("Total hours: " + requests.length);

        System.out.println("Window size: " + windowSize + " hours");

        System.out.println("\n===== BUSIEST 3-HOUR WINDOW =====");

        System.out.println(
            "Starting hour: " + busiestStart + ":00"
        );

        System.out.println(
            "Ending hour: " + (busiestEnd + 1) + ":00"
        );

        System.out.println(
            "Maximum requests: " + maximumSum
        );

        System.out.println("\n===== REQUEST DETAILS =====");

        for (int i = busiestStart; i <= busiestEnd; i++) {

            System.out.println(
                String.format("%02d:00", i)
                + " -> "
                + requests[i]
                + " requests"
            );
        }
    }
}

//Output:
//	
//	===== TRAFFIC ANALYSIS =====
//	Total hours: 24
//	Window size: 3 hours
//
//	===== BUSIEST 3-HOUR WINDOW =====
//	Starting hour: 8:00
//	Ending hour: 11:00
//	Maximum requests: 1950
//
//	===== REQUEST DETAILS =====
//	08:00 -> 600 requests
//	09:00 -> 700 requests
//	10:00 -> 650 requests
