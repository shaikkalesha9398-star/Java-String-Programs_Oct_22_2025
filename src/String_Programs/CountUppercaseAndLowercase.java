package String_Programs;

//Count uppercase and lowercase letters in a string
public class CountUppercaseAndLowercase 
{
 public static void main(String[] args)
 {
     // Input string
     String str = "Kalesha Shaik";

     // Initialize counters
     int uppercase = 0, lowercase = 0;

		String lowercaseLaters="";
		String uppercaseLaters="";


     // Loop through each character
     for (int i = 0; i < str.length(); i++) 
     {
         char ch = str.charAt(i);

         // Check if the character is uppercase
         if (ch >= 'A' && ch <= 'Z') {
             uppercase++;
             uppercaseLaters+=ch + "";
         }
         // Check if the character is lowercase
         else if (ch >= 'a' && ch <= 'z')
         {
             lowercase++;
             lowercaseLaters +=ch + "";
         }
     }

     // Display results
     System.out.println("Input String: " + str);
     System.out.println("Number of uppercase letters: " + uppercase);
     System.out.println("Number of lowercase letters: " + lowercase);
     System.out.println("Number of uppercaseLaters: " + uppercaseLaters);
     System.out.println("Number of lowercaseLaters: " + lowercaseLaters);
 }
}
