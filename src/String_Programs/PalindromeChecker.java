package String_Programs;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a string
        System.out.print("Enter a string: ");
        // Read the entire line entered by the user
        String input = scanner.nextLine();

        // Call the isPalindrome method to check if the input string is a palindrome
        if (isPalindrome(input)) {
            // If it returns true, print that the input is a palindrome
            System.out.println(input + " is a palindrome.");
        } else {
            // If it returns false, print that the input is NOT a palindrome
            System.out.println(input + " is NOT a palindrome.");
        }
        
        // Close the scanner to free resources
        scanner.close();
    }

    // Method to check if a given string is a palindrome
    public static boolean isPalindrome(String str) 
    {
    	// Start pointer at the beginning of the string
        int left = 0;   
        // End pointer at the last character of the string
        int right = str.length() - 1;

        // Loop until the two pointers meet in the middle
        while (left < right) {
            // Check if characters at the current pointers are different
            if (str.charAt(left) != str.charAt(right)) {
                // If any pair of characters doesn't match, the string is not a palindrome
                return false;
            }
            // Move the left pointer one step to the right
            left++;
            // Move the right pointer one step to the left
            right--;
        }
        // If the entire string is checked without mismatches, it is a palindrome
        return true;
    }
}