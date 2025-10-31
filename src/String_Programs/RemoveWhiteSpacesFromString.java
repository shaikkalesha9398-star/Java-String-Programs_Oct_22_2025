package String_Programs;
//Remove all white spaces from a string.

public class RemoveWhiteSpacesFromString 
{
    public static void main(String[] args) 
    {
        // Input string
        String str = "Automation Testing Is Interesting";

        // Replace all white spaces with empty string
        String result = str.replaceAll("\\s+", "");

        // Print the result
        System.out.println("Original String: " + str);
        
        System.out.println("String without spaces: " + result);
    }
}