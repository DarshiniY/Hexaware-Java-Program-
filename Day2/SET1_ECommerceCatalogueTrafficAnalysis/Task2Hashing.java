package com.ecommerce;

import java.util.HashMap;

public class Task2Hashing {

    static class Node {
        String sku;
        String productName;
        Node next;

        Node(String sku, String productName) {
            this.sku = sku;
            this.productName = productName;
            this.next = null;
        }
    }

    static class CustomHashTable {
        Node[] buckets;
        int capacity;

        CustomHashTable(int capacity) {
            this.capacity = capacity;
            buckets = new Node[capacity];
        }

        int getIndex(String sku) {
            return Math.floorMod(sku.hashCode(), capacity);
        }

        void put(String sku, String productName) {
            int index = getIndex(sku);

            Node newNode = new Node(sku, productName);

            if (buckets[index] == null) {
                buckets[index] = newNode;
            } else {
                Node current = buckets[index];

                while (current != null) {
                    if (current.sku.equals(sku)) {
                        current.productName = productName;
                        return;
                    }

                    if (current.next == null) {
                        break;
                    }

                    current = current.next;
                }

                current.next = newNode;
            }
        }

        String get(String sku) {
            int index = getIndex(sku);

            Node current = buckets[index];

            while (current != null) {
                if (current.sku.equals(sku)) {
                    return current.productName;
                }

                current = current.next;
            }

            return null;
        }

        void displayBucket(int index) {
            Node current = buckets[index];

            while (current != null) {
                System.out.print(current.sku + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }

    public static void main(String[] args) {

        System.out.println("===== COLLISION DEMONSTRATION =====");

        CustomHashTable smallTable = new CustomHashTable(5);

        String sku1 = "SKU10001";
        String sku2 = "SKU10006";

        smallTable.put(sku1, "Laptop");
        smallTable.put(sku2, "Keyboard");

        int index1 = smallTable.getIndex(sku1);
        int index2 = smallTable.getIndex(sku2);

        System.out.println(sku1 + " bucket index: " + index1);
        System.out.println(sku2 + " bucket index: " + index2);

        System.out.println("Both SKUs are stored in the same bucket.");

        System.out.print("Bucket contents: ");
        smallTable.displayBucket(index1);

        System.out.println("\n===== COLLISION LOOKUP =====");

        System.out.println(sku1 + ": " + smallTable.get(sku1));
        System.out.println(sku2 + ": " + smallTable.get(sku2));

        System.out.println("\n===== 100,000 SKU LOOKUP COMPARISON =====");

        int totalSKUs = 100000;

        CustomHashTable customTable =
                new CustomHashTable(131071);

        HashMap<String, String> hashMap =
                new HashMap<>();

        for (int i = 0; i < totalSKUs; i++) {

            String sku = "SKU" + i;
            String productName = "Product" + i;

            customTable.put(sku, productName);
            hashMap.put(sku, productName);
        }

        long customStart = System.nanoTime();

        int customFound = 0;

        for (int i = 0; i < totalSKUs; i++) {

            String sku = "SKU" + i;

            if (customTable.get(sku) != null) {
                customFound++;
            }
        }

        long customEnd = System.nanoTime();

        long hashMapStart = System.nanoTime();

        int hashMapFound = 0;

        for (int i = 0; i < totalSKUs; i++) {

            String sku = "SKU" + i;

            if (hashMap.get(sku) != null) {
                hashMapFound++;
            }
        }

        long hashMapEnd = System.nanoTime();

        double customTime =
                (customEnd - customStart) / 1_000_000.0;

        double hashMapTime =
                (hashMapEnd - hashMapStart) / 1_000_000.0;

        System.out.println("Total SKUs: " + totalSKUs);

        System.out.println("\nCustom Hash Table:");
        System.out.println("Products found: " + customFound);
        System.out.println("Lookup time: " + customTime + " ms");

        System.out.println("\nJava HashMap:");
        System.out.println("Products found: " + hashMapFound);
        System.out.println("Lookup time: " + hashMapTime + " ms");
    }
}

//Output:
//	
//	===== COLLISION DEMONSTRATION =====
//	SKU10001 bucket index: 2
//	SKU10006 bucket index: 2
//	Both SKUs are stored in the same bucket.
//	Bucket contents: SKU10001 -> SKU10006 -> null
//
//	===== COLLISION LOOKUP =====
//	SKU10001: Laptop
//	SKU10006: Keyboard
//
//	===== 100,000 SKU LOOKUP COMPARISON =====
//	Total SKUs: 100000
//
//	Custom Hash Table:
//	Products found: 100000
//	Lookup time: 28.2605 ms
//
//	Java HashMap:
//	Products found: 100000
//	Lookup time: 13.4418 ms