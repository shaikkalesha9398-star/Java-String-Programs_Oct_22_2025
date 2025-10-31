package String_Programs;

//Write a Java Program to remove all starting and ending spaces from a string ? 

public class RemoveSpaces {

	public static void main(String[] args) 
    {
        // Input string with leading and trailing spaces
        String str = "   Automation Testing   ";

        // Print the original string with spaces (quotes added for clarity)
        System.out.println("Original String: '" + str + "'");

        // Remove leading and trailing spaces using trim()
        String trimmedStr = str.trim();

        // Print the trimmed string
        System.out.println("String after removing leading and trailing spaces: '" + trimmedStr + "'");
    }
}