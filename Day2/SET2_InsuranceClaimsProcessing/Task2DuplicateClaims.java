package com.insurance;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Task2DuplicateClaims {

    static class InsuranceClaim {

        int claimId;
        String policyNumber;
        String incidentDate;

        InsuranceClaim(
                int claimId,
                String policyNumber,
                String incidentDate) {

            this.claimId = claimId;
            this.policyNumber = policyNumber;
            this.incidentDate = incidentDate;
        }
    }

    static String normalizePolicy(String policyNumber) {

        return policyNumber
                .trim()
                .replaceAll("\\s+", "")
                .toUpperCase();
    }

    static String generateKey(InsuranceClaim claim) {

        String policy = normalizePolicy(claim.policyNumber);

        return policy + "_" + claim.incidentDate.trim();
    }

    static void detectDuplicates(InsuranceClaim[] claims) {

        Map<String, Integer> claimMap = new HashMap<>();

        Set<String> duplicateKeys = new HashSet<>();

        if (claims.length == 0) {
            System.out.println("No claims available.");
            return;
        }

        System.out.println("===== DUPLICATE CLAIM DETECTION =====");

        for (InsuranceClaim claim : claims) {

            String key = generateKey(claim);

            if (claimMap.containsKey(key)) {

                int originalClaimId = claimMap.get(key);

                System.out.println(
                        "Duplicate detected: Claim "
                        + claim.claimId
                        + " matches Claim "
                        + originalClaimId
                );

                duplicateKeys.add(key);

            } else {

                claimMap.put(key, claim.claimId);

                System.out.println(
                        "Claim " + claim.claimId
                        + " registered successfully."
                );
            }
        }

        System.out.println("\n===== DUPLICATE SUMMARY =====");

        if (duplicateKeys.isEmpty()) {
            System.out.println("No duplicate claims found.");
        } else {
            System.out.println(
                    "Number of duplicate claim groups: "
                    + duplicateKeys.size()
            );
        }
    }

    static void demonstrateCollision() {

        System.out.println("\n===== HASH COLLISION DEMONSTRATION =====");

        String key1 = "POLICY123_2026-12-10";
        String key2 = "POLICY456_2026-12-10";

        int bucketCount = 5;

        int index1 = Math.floorMod(key1.hashCode(), bucketCount);
        int index2 = Math.floorMod(key2.hashCode(), bucketCount);

        System.out.println("Key 1: " + key1);
        System.out.println("Key 2: " + key2);

        System.out.println("Bucket index of Key 1: " + index1);
        System.out.println("Bucket index of Key 2: " + index2);

        if (index1 == index2) {
            System.out.println("Collision occurred.");
        } else {
            System.out.println("No collision for these two keys.");
        }

        Map<String, String> map = new HashMap<>();

        map.put(key1, "Claim Group A");
        map.put(key2, "Claim Group B");

        System.out.println("HashMap Key 1: " + map.get(key1));
        System.out.println("HashMap Key 2: " + map.get(key2));
    }

    public static void main(String[] args) {

        InsuranceClaim[] claims = {

            new InsuranceClaim(
                    1001, "POLICY123", "2026-12-10"),

            new InsuranceClaim(
                    1002, "policy123", "2026-12-10"),

            new InsuranceClaim(
                    1003, "POLICY 123", "2026-12-10"),

            new InsuranceClaim(
                    1004, "POLICY456", "2026-12-10"),

            new InsuranceClaim(
                    1005, "POLICY123", "2026-12-11"),

            new InsuranceClaim(
                    1006, "POLICY456", "2026-12-10")
        };

        detectDuplicates(claims);

        demonstrateCollision();

        System.out.println("\n===== EMPTY INPUT TEST =====");

        InsuranceClaim[] emptyClaims = {};

        detectDuplicates(emptyClaims);
    }
}

//Output:
//	
//	===== DUPLICATE CLAIM DETECTION =====
//	Claim 1001 registered successfully.
//	Duplicate detected: Claim 1002 matches Claim 1001
//	Duplicate detected: Claim 1003 matches Claim 1001
//	Claim 1004 registered successfully.
//	Claim 1005 registered successfully.
//	Duplicate detected: Claim 1006 matches Claim 1004
//
//	===== DUPLICATE SUMMARY =====
//	Number of duplicate claim groups: 2
//
//	===== HASH COLLISION DEMONSTRATION =====
//	Key 1: POLICY123_2026-12-10
//	Key 2: POLICY456_2026-12-10
//	Bucket index of Key 1: 4
//	Bucket index of Key 2: 0
//	No collision for these two keys.
//	HashMap Key 1: Claim Group A
//	HashMap Key 2: Claim Group B
//
//	===== EMPTY INPUT TEST =====
//	No claims available.
