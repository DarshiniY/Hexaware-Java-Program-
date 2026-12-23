package com.ecommerce;

public class Task5TwoPointers {

    public static void main(String[] args) {

        int[] orderValues = {
            10, 20, 30, 40, 50, 60, 70, 80
        };

        int giftCardValue = 100;

        int left = 0;
        int right = orderValues.length - 1;

        int pairCount = 0;

        System.out.println("===== GIFT CARD PAIR ANALYSIS =====");

        System.out.println("Gift Card Value: " + giftCardValue);

        System.out.println("\n===== MATCHING ORDER PAIRS =====");

        while (left < right) {

            int sum = orderValues[left] + orderValues[right];

            if (sum == giftCardValue) {

                System.out.println(
                    orderValues[left] + " + "
                    + orderValues[right] + " = "
                    + giftCardValue
                );

                pairCount++;

                left++;
                right--;

            } else if (sum < giftCardValue) {

                left++;

            } else {

                right--;
            }
        }

        System.out.println("\nTotal matching pairs: " + pairCount);
    }
}

//Output:
//	
//	===== GIFT CARD PAIR ANALYSIS =====
//	Gift Card Value: 100
//
//	===== MATCHING ORDER PAIRS =====
//	20 + 80 = 100
//	30 + 70 = 100
//	40 + 60 = 100
//
//	Total matching pairs: 3
