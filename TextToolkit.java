import java.util.Scanner;

public class TextToolkit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("TEXT TOOLKIT");
        System.out.print("Enter your text: ");
        String text = sc.nextLine();

        while (true) {

            System.out.println("\nChoose an option:");
            System.out.println("1. Word and Character Count");
            System.out.println("2. Reverse Text");
            System.out.println("3. Palindrome Check");
            System.out.println("4. Vowel and Consonant Count");
            System.out.println("5. Convert Case (Upper / Lower)");
            System.out.println("6. Enter New Text");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number from 1 to 7.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 7) {
                System.out.println("Exiting Text Toolkit.");
                break;
            }

            switch (choice) {
                case 1:
                    countWordsAndChars(text);
                    break;
                case 2:
                    System.out.println("Reversed text: " + reverseText(text));
                    break;
                case 3:
                    if (isPalindrome(text)) {
                        System.out.println("It is a palindrome.");
                    }
                    else {
                        System.out.println("It is not a palindrome.");
                    }
                    break;
                case 4:
                    countVowelsAndConsonants(text);
                    break;
                case 5:
                    System.out.println("Uppercase: " + text.toUpperCase());
                    System.out.println("Lowercase: " + text.toLowerCase());
                    break;
                case 6:
                    System.out.print("Enter new text: ");
                    text = sc.nextLine();
                    break;
                default:
                    System.out.println("Please enter a choice between 1 and 7.");
            }
        }

        sc.close();
    }

    static void countWordsAndChars(String text) {
        int charsWithSpaces = text.length();
        int charsWithoutSpaces = 0;
        int words = 0;
        boolean inWord = false;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (!Character.isWhitespace(ch)) {
                charsWithoutSpaces++;
                if (!inWord) {
                    words++;
                    inWord = true;
                }
            }
            else {
                inWord = false;
            }
        }

        System.out.println("Words: " + words);
        System.out.println("Characters (with spaces): " + charsWithSpaces);
        System.out.println("Characters (without spaces): " + charsWithoutSpaces);
    }

    static String reverseText(String text) {
        StringBuilder reversed = new StringBuilder(text.length());

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }

        return reversed.toString();
    }

    static boolean isPalindrome(String text) {
        StringBuilder cleaned = new StringBuilder();
        String lower = text.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);

            if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                cleaned.append(ch);
            }
        }

        if (cleaned.length() == 0) {
            return false;
        }

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    static void countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;
        String lower = text.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                }
                else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}
