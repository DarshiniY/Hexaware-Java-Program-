
package com.logistics;

public class Task4DeliveryWindow {

    static void findHighestAverage(int[] parcels, int windowSize) {

        if (parcels.length == 0) {
            System.out.println("No hourly parcel data available.");
            return;
        }

        if (windowSize <= 0 || windowSize > parcels.length) {
            System.out.println("Invalid window size.");
            return;
        }

        int currentSum = 0;

        for (int i = 0; i < windowSize; i++) {
            currentSum += parcels[i];
        }

        int maxSum = currentSum;
        int bestStart = 0;

        for (int i = windowSize; i < parcels.length; i++) {

            currentSum = currentSum + parcels[i]
                    - parcels[i - windowSize];

            if (currentSum > maxSum) {

                maxSum = currentSum;
                bestStart = i - windowSize + 1;
            }
        }

        double highestAverage = (double) maxSum / windowSize;

        System.out.println("===== DELIVERY WINDOW ANALYSIS =====");

        System.out.println(
                "Window size: " + windowSize + " hours"
        );

        System.out.println(
                "Starting hour: " + (bestStart + 1)
        );

        System.out.println(
                "Ending hour: " + (bestStart + windowSize)
        );

        System.out.println(
                "Total parcels: " + maxSum
        );

        System.out.println(
                "Highest average: " + highestAverage
        );

        System.out.println("Parcel counts in best window:");

        for (int i = bestStart; i < bestStart + windowSize; i++) {

            System.out.println(
                    "Hour " + (i + 1) + ": " + parcels[i]
            );
        }
    }

    public static void main(String[] args) {

        int[] hourlyParcels = {
            40, 50, 60, 70, 80, 90, 30, 40
        };

        findHighestAverage(hourlyParcels, 4);

        System.out.println("\n===== EMPTY INPUT TEST =====");

        int[] emptyData = {};

        findHighestAverage(emptyData, 4);

        System.out.println("\n===== INVALID WINDOW TEST =====");

        findHighestAverage(hourlyParcels, 10);

        System.out.println("\n===== WINDOW SIZE ONE TEST =====");

        findHighestAverage(hourlyParcels, 1);

        System.out.println("\n===== ALL VALUES EQUAL TEST =====");

        int[] equalParcels = {
            50, 50, 50, 50, 50, 50
        };

        findHighestAverage(equalParcels, 4);
    }
}

//Output:

//===== DELIVERY WINDOW ANALYSIS =====
//Window size: 4 hours
//Starting hour: 3
//Ending hour: 6
//Total parcels: 300
//Highest average: 75.0
//Parcel counts in best window:
//Hour 3: 60
//Hour 4: 70
//Hour 5: 80
//Hour 6: 90
//
//===== EMPTY INPUT TEST =====
//No hourly parcel data available.
//
//===== INVALID WINDOW TEST =====
//Invalid window size.
//
//===== WINDOW SIZE ONE TEST =====
//===== DELIVERY WINDOW ANALYSIS =====
//Window size: 1 hours
//Starting hour: 6
//Ending hour: 6
//Total parcels: 90
//Highest average: 90.0
//Parcel counts in best window:
//Hour 6: 90
//
//===== ALL VALUES EQUAL TEST =====
//===== DELIVERY WINDOW ANALYSIS =====
//Window size: 4 hours
//Starting hour: 1
//Ending hour: 4
//Total parcels: 200
//Highest average: 50.0
//Parcel counts in best window:
//Hour 1: 50
//Hour 2: 50
//Hour 3: 50
//Hour 4: 50
