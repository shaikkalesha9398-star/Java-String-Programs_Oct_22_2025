package String_Programs;

//Count vowels and consonants in a string.
public class CountVowelsAndConsonants {
    public static void main(String[] args) {
        // Input string
        String str = "Kalesha Shaik";

        // Convert to lowercase for easy comparison
        str = str.toLowerCase();
        

        // Initialize counters
        int vowels = 0;
        int consonants = 0;
        String vowelLetters = "" ;
        String	consonantLetters = "";

        // Loop through each character in the string
        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);

            // Check if the character is a letter (between a and z)
            if (ch >= 'a' && ch <= 'z') {
                // If the character is a vowel
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                {
                    vowels++;
                    vowelLetters += ch + " ";
                } 
                // Otherwise, it's a consonant
                else {
                    consonants++;
                    consonantLetters += ch + " ";
                }
            }
        }

        // Display the results
        System.out.println("Input String: " + str);
        System.out.println("Vowels: " + vowelLetters);
        System.out.println("Consonants: " + consonantLetters);
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
    }
}