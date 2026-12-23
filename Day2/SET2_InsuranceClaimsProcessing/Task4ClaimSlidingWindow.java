
package com.insurance;

public class Task4ClaimSlidingWindow {

    static void findLongestRun(int[] claims) {

        if (claims.length == 0) {
            System.out.println("No claim data available.");
            return;
        }

        int start = 0;
        int longestRun = 0;
        int bestStart = -1;
        int bestEnd = -1;

        for (int end = 0; end < claims.length; end++) {

            if (claims[end] > 100) {

                int currentRun = end - start + 1;

                if (currentRun > longestRun) {

                    longestRun = currentRun;
                    bestStart = start;
                    bestEnd = end;
                }

            } else {

                start = end + 1;
            }
        }

        System.out.println("===== CLAIM SPIKE ANALYSIS =====");

        if (longestRun == 0) {

            System.out.println(
                    "No days exceeded 100 claims."
            );

        } else {

            System.out.println(
                    "Longest consecutive run: "
                    + longestRun + " days"
            );

            System.out.println(
                    "Starting day: " + (bestStart + 1)
            );

            System.out.println(
                    "Ending day: " + (bestEnd + 1)
            );

            System.out.println("Claim counts:");

            for (int i = bestStart; i <= bestEnd; i++) {

                System.out.println(
                        "Day " + (i + 1) + ": " + claims[i]
                );
            }
        }
    }

    public static void main(String[] args) {

        int[] dailyClaims = {
            80, 120, 135, 150, 90,
            110, 125, 140, 160, 70,
            115, 130, 95, 105, 120
        };

        findLongestRun(dailyClaims);

        System.out.println("\n===== EMPTY INPUT TEST =====");

        int[] emptyClaims = {};

        findLongestRun(emptyClaims);

        System.out.println("\n===== NO QUALIFYING DAYS TEST =====");

        int[] normalClaims = {
            50, 80, 100, 90, 75
        };

        findLongestRun(normalClaims);

        System.out.println("\n===== SINGLE DAY TEST =====");

        int[] singleDay = {150};

        findLongestRun(singleDay);
    }
}

//Output:
//	
//	===== CLAIM SPIKE ANALYSIS =====
//	Longest consecutive run: 4 days
//	Starting day: 6
//	Ending day: 9
//	Claim counts:
//	Day 6: 110
//	Day 7: 125
//	Day 8: 140
//	Day 9: 160
//
//	===== EMPTY INPUT TEST =====
//	No claim data available.
//
//	===== NO QUALIFYING DAYS TEST =====
//	===== CLAIM SPIKE ANALYSIS =====
//	No days exceeded 100 claims.
//
//	===== SINGLE DAY TEST =====
//	===== CLAIM SPIKE ANALYSIS =====
//	Longest consecutive run: 1 days
//	Starting day: 1
//	Ending day: 1
//	Claim counts:
//	Day 1: 150