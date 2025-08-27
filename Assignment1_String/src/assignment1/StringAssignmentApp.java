package assignment1;

import java.util.Scanner;

class StringUtility {
    int countVowels(String str) {
        int count = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }

    int countConsonants(String str) {
        int count = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if (Character.isLetter(c) && "aeiou".indexOf(c) == -1) count++;
        }
        return count;
    }

    boolean isPalindrome(String str) {
        String rev = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(rev);
    }

    String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    String toUpperCase(String str) {
        return str.toUpperCase();
    }

    String toLowerCase(String str) {
        return str.toLowerCase();
    }

    String replaceWord(String str, String oldWord, String newWord) {
        return str.replace(oldWord, newWord);
    }
}

public class StringAssignmentApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			StringUtility util = new StringUtility();
			char ch;

			do {
			    System.out.println("********** STRING MENU **********");
			    System.out.println("1. Count Vowels");
			    System.out.println("2. Count Consonants");
			    System.out.println("3. Check Palindrome");
			    System.out.println("4. Reverse String");
			    System.out.println("5. Uppercase");
			    System.out.println("6. Lowercase");
			    System.out.println("7. Replace Word");
			    System.out.println("8. Exit");
			    System.out.println("**********************************");
			    System.out.print("Enter choice: ");
			    int choice = sc.nextInt();
			    sc.nextLine(); // consume newline

			    switch (choice) {
			        case 1:
			            System.out.print("Enter string: ");
			            String str1 = sc.nextLine();
			            System.out.println("Vowels: " + util.countVowels(str1));
			            break;

			        case 2:
			            System.out.print("Enter string: ");
			            String str2 = sc.nextLine();
			            System.out.println("Consonants: " + util.countConsonants(str2));
			            break;

			        case 3:
			            System.out.print("Enter string: ");
			            String str3 = sc.nextLine();
			            System.out.println(util.isPalindrome(str3) ? "Palindrome" : "Not Palindrome");
			            break;

			        case 4:
			            System.out.print("Enter string: ");
			            String str4 = sc.nextLine();
			            System.out.println("Reversed: " + util.reverseString(str4));
			            break;

			        case 5:
			            System.out.print("Enter string: ");
			            String str5 = sc.nextLine();
			            System.out.println("Uppercase: " + util.toUpperCase(str5));
			            break;

			        case 6:
			            System.out.print("Enter string: ");
			            String str6 = sc.nextLine();
			            System.out.println("Lowercase: " + util.toLowerCase(str6));
			            break;

			        case 7:
			            System.out.print("Enter string: ");
			            String str7 = sc.nextLine();
			            System.out.print("Word to replace: ");
			            String oldWord = sc.nextLine();
			            System.out.print("New word: ");
			            String newWord = sc.nextLine();
			            System.out.println("Result: " + util.replaceWord(str7, oldWord, newWord));
			            break;

			        case 8:
			            System.out.println("Exiting...");
			            sc.close();
			            return;

			        default:
			            System.out.println("Invalid choice!");
			    }

			    System.out.print("\nBack to Menu? (Y/N): ");
			    ch = sc.next().charAt(0);

			} while (ch == 'Y' || ch == 'y');
		}
    }
}
