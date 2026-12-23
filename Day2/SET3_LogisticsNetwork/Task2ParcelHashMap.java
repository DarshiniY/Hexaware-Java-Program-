
package com.logistics;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Task2ParcelHashMap {

    static class ScanRecord {

        String trackingNumber;
        int hubCode;

        ScanRecord(String trackingNumber, int hubCode) {
            this.trackingNumber = trackingNumber;
            this.hubCode = hubCode;
        }
    }

    static void detectDuplicateScans(ScanRecord[] records) {

        Map<String, Set<Integer>> parcelMap = new HashMap<>();

        int duplicateCount = 0;

        if (records.length == 0) {
            System.out.println("No parcel scan records available.");
            return;
        }

        System.out.println("===== PARCEL SCAN ANALYSIS =====");

        for (ScanRecord record : records) {

            String trackingNumber =
                    record.trackingNumber.trim().toUpperCase();

            int hubCode = record.hubCode;

            parcelMap.putIfAbsent(
                    trackingNumber,
                    new HashSet<Integer>()
            );

            Set<Integer> scannedHubs =
                    parcelMap.get(trackingNumber);

            if (scannedHubs.contains(hubCode)) {

                System.out.println(
                        "Duplicate scan detected: Parcel "
                        + trackingNumber
                        + " scanned again at Hub "
                        + hubCode
                );

                duplicateCount++;

            } else {

                scannedHubs.add(hubCode);

                System.out.println(
                        "Parcel " + trackingNumber
                        + " scanned successfully at Hub "
                        + hubCode
                );
            }
        }

        System.out.println("\n===== SCAN SUMMARY =====");

        System.out.println(
                "Total duplicate scans: " + duplicateCount
        );

        System.out.println(
                "Unique parcels: " + parcelMap.size()
        );
    }

    static void displayParcelLookup(
            Map<String, Set<Integer>> parcelMap) {

        System.out.println("\n===== PARCEL TRACKING LOOKUP =====");

        if (parcelMap.isEmpty()) {
            System.out.println("No parcel records found.");
            return;
        }

        for (String trackingNumber : parcelMap.keySet()) {

            System.out.println(
                    trackingNumber + " -> "
                    + parcelMap.get(trackingNumber)
            );
        }
    }

    public static void main(String[] args) {

        ScanRecord[] records = {

            new ScanRecord("TRK101", 50),
            new ScanRecord("TRK102", 30),
            new ScanRecord("TRK101", 50),
            new ScanRecord("TRK101", 70),
            new ScanRecord("TRK103", 40),
            new ScanRecord("TRK102", 30),
            new ScanRecord("TRK104", 50)
        };

        Map<String, Set<Integer>> parcelMap = new HashMap<>();

        System.out.println("===== PARCEL SCAN ANALYSIS =====");

        int duplicateCount = 0;

        for (ScanRecord record : records) {

            String trackingNumber =
                    record.trackingNumber.trim().toUpperCase();

            int hubCode = record.hubCode;

            parcelMap.putIfAbsent(
                    trackingNumber,
                    new HashSet<Integer>()
            );

            Set<Integer> scannedHubs =
                    parcelMap.get(trackingNumber);

            if (scannedHubs.contains(hubCode)) {

                System.out.println(
                        "Duplicate scan detected: Parcel "
                        + trackingNumber
                        + " scanned again at Hub "
                        + hubCode
                );

                duplicateCount++;

            } else {

                scannedHubs.add(hubCode);

                System.out.println(
                        "Parcel " + trackingNumber
                        + " scanned successfully at Hub "
                        + hubCode
                );
            }
        }

        System.out.println("\n===== SCAN SUMMARY =====");

        System.out.println(
                "Total duplicate scans: " + duplicateCount
        );

        System.out.println(
                "Unique parcels: " + parcelMap.size()
        );

        displayParcelLookup(parcelMap);

        System.out.println("\n===== PARCEL SEARCH TEST =====");

        String searchNumber = "TRK101";

        if (parcelMap.containsKey(searchNumber)) {

            System.out.println(
                    searchNumber + " found at hubs: "
                    + parcelMap.get(searchNumber)
            );

        } else {

            System.out.println(
                    searchNumber + " not found."
            );
        }

        System.out.println("\n===== EMPTY INPUT TEST =====");

        ScanRecord[] emptyRecords = {};

        detectDuplicateScans(emptyRecords);
    }
}

//Output:
//	
//	===== PARCEL SCAN ANALYSIS =====
//	Parcel TRK101 scanned successfully at Hub 50
//	Parcel TRK102 scanned successfully at Hub 30
//	Duplicate scan detected: Parcel TRK101 scanned again at Hub 50
//	Parcel TRK101 scanned successfully at Hub 70
//	Parcel TRK103 scanned successfully at Hub 40
//	Duplicate scan detected: Parcel TRK102 scanned again at Hub 30
//	Parcel TRK104 scanned successfully at Hub 50
//
//	===== SCAN SUMMARY =====
//	Total duplicate scans: 2
//	Unique parcels: 4
//
//	===== PARCEL TRACKING LOOKUP =====
//	TRK104 -> [50]
//	TRK101 -> [50, 70]
//	TRK103 -> [40]
//	TRK102 -> [30]
//
//	===== PARCEL SEARCH TEST =====
//	TRK101 found at hubs: [50, 70]
//
//	===== EMPTY INPUT TEST =====
//	No parcel scan records available.
