
package com.insurance;

import java.util.Arrays;

public class Task5MergeClaims {

    static int[] mergeClaims(int[] office1, int[] office2) {

        int n = office1.length;
        int m = office2.length;

        int[] merged = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {

            if (office1[i] <= office2[j]) {

                merged[k] = office1[i];
                i++;

            } else {

                merged[k] = office2[j];
                j++;
            }

            k++;
        }

        while (i < n) {

            merged[k] = office1[i];

            i++;
            k++;
        }

        while (j < m) {

            merged[k] = office2[j];

            j++;
            k++;
        }

        return merged;
    }

    static void displayClaims(int[] claims) {

        if (claims.length == 0) {
            System.out.println("No claims available.");
            return;
        }

        for (int claimId : claims) {
            System.out.print(claimId + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] office1 = {
            101, 103, 105, 108, 110
        };

        int[] office2 = {
            102, 104, 106, 107, 109
        };

        System.out.println("===== REGIONAL OFFICE 1 =====");

        displayClaims(office1);

        System.out.println("\n===== REGIONAL OFFICE 2 =====");

        displayClaims(office2);

        int[] merged = mergeClaims(office1, office2);

        System.out.println("\n===== MERGED CLAIM LIST =====");

        displayClaims(merged);

        System.out.println("\n===== DUPLICATE CLAIM ID TEST =====");

        int[] duplicateOffice1 = {
            101, 103, 105
        };

        int[] duplicateOffice2 = {
            102, 103, 106
        };

        int[] duplicateMerged =
                mergeClaims(duplicateOffice1, duplicateOffice2);

        displayClaims(duplicateMerged);

        System.out.println("\n===== FIRST OFFICE EMPTY TEST =====");

        int[] emptyOffice = {};

        int[] result1 = mergeClaims(emptyOffice, office2);

        displayClaims(result1);

        System.out.println("\n===== SECOND OFFICE EMPTY TEST =====");

        int[] result2 = mergeClaims(office1, emptyOffice);

        displayClaims(result2);

        System.out.println("\n===== BOTH OFFICES EMPTY TEST =====");

        int[] result3 = mergeClaims(emptyOffice, emptyOffice);

        displayClaims(result3);
    }
}

//Output:
//	
//===== REGIONAL OFFICE 1 =====
//101 103 105 108 110 
//
//===== REGIONAL OFFICE 2 =====
//102 104 106 107 109 
//
//===== MERGED CLAIM LIST =====
//101 102 103 104 105 106 107 108 109 110 
//
//===== DUPLICATE CLAIM ID TEST =====
//101 102 103 103 105 106 
//
//===== FIRST OFFICE EMPTY TEST =====
//102 104 106 107 109 
//
//===== SECOND OFFICE EMPTY TEST =====
//101 103 105 108 110 
//
//===== BOTH OFFICES EMPTY TEST =====
//No claims available.
