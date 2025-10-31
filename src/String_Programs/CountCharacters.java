package String_Programs;
//Program to count the number of characters in a string
public class CountCharacters 
{
	 public static void main(String args[])
	    {
	        // Input string
	        String str = "Automation Testing";

	        // Remove leading and trailing spaces
	        str = str.trim();

	        // Count total characters (including spaces)
	        int totalCharacters = str.length();

	        // Count total characters (excluding spaces)
	        int withoutSpaces = str.replace(" ", "").length();

	        // Print the string and counts
	        System.out.println("Original String: " + str);
	        System.out.println("Total characters (including spaces): " + totalCharacters);
	        System.out.println("Total characters (excluding spaces): " + withoutSpaces);

	        // Print all characters (including spaces)
	        System.out.print("\nCharacters (including spaces): ");
	        for (char ch : str.toCharArray())
	        {
	            System.out.print(ch);
	        }

	        // Print characters excluding spaces
	        System.out.print("\nCharacters (excluding spaces): ");
	        for (char ch : str.toCharArray())
	        {
	            if (ch != ' ')
	            {
	                System.out.print(ch);
	            }
	        }
	    }
	}


