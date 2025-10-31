package String_Programs;

//Write a java program to count the total number of occurrences of a given charcters in a string

public class CountCharacterOccurrences 
{
	public static void main(String[] args) 
    {
        // Input string
        String str = "Automation Testing";

        // Character to count
        char target = 't'; // you can change this character

        // Convert both string and target to lowercase (to make it case-insensitive)
        str = str.toLowerCase();
        target = Character.toLowerCase(target);

        // Initialize counter
        int count = 0;

        // Loop through each character in the string
        for (char ch : str.toCharArray()) 
        {
            if (ch == target) 
            {
                count++;
            }
        }

        // Print the result
        System.out.println("Original String: " + str);
        System.out.println("Character to count: '" + target + "'");
        System.out.println("Number of occurrences: " + count);
    }
}



