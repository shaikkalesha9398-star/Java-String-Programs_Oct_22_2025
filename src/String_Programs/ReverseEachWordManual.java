package String_Programs;
//Write a java Program to reverse each word of a given string
public class ReverseEachWordManual
{

	 public static void main(String[] args) 
	    {
	        // Input string
	        String str = "Java is easy";

	        // Split the string into words
	        String[] words = str.split(" ");

	        // String to store the result
	        String result = "";

	        // Loop through each word
	        for (String word : words) 
	        {
	            // Reverse each word manually
	            String reversedWord = "";
	            for (int i = word.length() - 1; i >= 0; i--) 
	            {
	                reversedWord += word.charAt(i);
	            }

	            // Add reversed word to the result with a space
	            result += reversedWord + " ";
	        }

	        // Remove the trailing space and print
	        System.out.println("Original String: " + str);
	        System.out.println("String after reversing each word: " +result.trim());
	    }
	}
