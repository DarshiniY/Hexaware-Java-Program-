
package com.logistics;

public class Task5RoutePalindrome {

    static boolean isPalindrome(String route) {

        if (route == null) {
            return false;
        }

        StringBuilder cleanedRoute = new StringBuilder();

        for (int i = 0; i < route.length(); i++) {

            char ch = route.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                cleanedRoute.append(
                        Character.toUpperCase(ch)
                );
            }
        }

        if (cleanedRoute.length() == 0) {
            return false;
        }

        int left = 0;
        int right = cleanedRoute.length() - 1;

        while (left < right) {

            if (cleanedRoute.charAt(left)
                    != cleanedRoute.charAt(right)) {

                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    static void checkRoute(String route) {

        System.out.println("Route: " + route);

        if (isPalindrome(route)) {
            System.out.println("Result: Palindrome");
        } else {
            System.out.println("Result: Not a palindrome");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("===== DELIVERY ROUTE PALINDROME CHECK =====");

        checkRoute("A-B-C-B-A");

        checkRoute("HUB1-HUB2-HUB1");

        checkRoute("A-B-C-D");

        checkRoute("A, b, A");

        checkRoute("Hub1_Hub2_Hub1");

        System.out.println("===== EMPTY ROUTE TEST =====");

        checkRoute("");

        System.out.println("===== SEPARATOR ONLY TEST =====");

        checkRoute("---,,,___");

        System.out.println("===== SINGLE HUB TEST =====");

        checkRoute("HUB10");

        System.out.println("===== CASE INSENSITIVE TEST =====");

        checkRoute("hub1-HUB2-Hub1");

        System.out.println("===== NULL INPUT TEST =====");

        System.out.println(
                "Null route palindrome: " + isPalindrome(null)
        );
    }
}

//Output:
//	
//	===== DELIVERY ROUTE PALINDROME CHECK =====
//	Route: A-B-C-B-A
//	Result: Palindrome
//
//	Route: HUB1-HUB2-HUB1
//	Result: Not a palindrome
//
//	Route: A-B-C-D
//	Result: Not a palindrome
//
//	Route: A, b, A
//	Result: Palindrome
//
//	Route: Hub1_Hub2_Hub1
//	Result: Not a palindrome
//
//	===== EMPTY ROUTE TEST =====
//	Route: 
//	Result: Not a palindrome
//
//	===== SEPARATOR ONLY TEST =====
//	Route: ---,,,___
//	Result: Not a palindrome
//
//	===== SINGLE HUB TEST =====
//	Route: HUB10
//	Result: Not a palindrome
//
//	===== CASE INSENSITIVE TEST =====
//	Route: hub1-HUB2-Hub1
//	Result: Not a palindrome
//
//	===== NULL INPUT TEST =====
//	Null route palindrome: false
