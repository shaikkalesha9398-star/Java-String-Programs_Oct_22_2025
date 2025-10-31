package String_Programs;
//Write a Java program to find the first repeated and non-repeated character in the given string.
public class FirstRepeatedAndNonRepeatedChar
{
	public static void main(String[] args) {
        // Input string
        String str = "java is easy";

        // Convert to lowercase and remove spaces
        str = str.toLowerCase().replace(" ", "");

        char[] chars = str.toCharArray();
        char firstRepeated = '\0';     // null character (for initialization)
        char firstNonRepeated = '\0';

        // Find the first repeated character
        for (int i = 0; i < chars.length; i++) 
        {
            boolean isRepeated = false;

            for (int j = i + 1; j < chars.length; j++)
            {
                if (chars[i] == chars[j]) 
                {
                    firstRepeated = chars[i];
                    isRepeated = true;
                    break;
                }
            }

            if (isRepeated)
            {
                break;
            }
        }

        // Find the first non-repeated character
        for (int i = 0; i < chars.length; i++) 
        {
            boolean isUnique = true;

            for (int j = 0; j < chars.length; j++)
            {
                if (i != j && chars[i] == chars[j]) 
                {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) 
            {
                firstNonRepeated = chars[i];
                break;
            }
        }

        // Display results
        System.out.println("Input String: " + str);
        if (firstRepeated != '\0')
            System.out.println("First Repeated Character: " + firstRepeated);
        else
            System.out.println("No repeated character found.");

        if (firstNonRepeated != '\0')
            System.out.println("First Non-Repeated Character: " + firstNonRepeated);
        else
            System.out.println("No non-repeated character found.");
    }
}