import java.util.Scanner;

public class TextToolkit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("TEXT TOOLKIT");
        System.out.print("Enter your text: ");
        String text = sc.nextLine();

        while (true) {

            System.out.println("\nTEXT TOOLKIT MENU");
            System.out.println("1. Count Words");
            System.out.println("2. Count Characters");
            System.out.println("3. Count Vowels");
            System.out.println("4. Reverse Text");
            System.out.println("5. Check Palindrome");
            System.out.println("6. Find Longest Word");
            System.out.println("7. Enter New Text");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    countWords(text);
                    break;

                case 2:
                    System.out.println("Total Characters: " + text.length());
                    break;

                case 3:
                    countVowels(text);
                    break;

                case 4:
                    System.out.println("Reversed Text: " + reverseText(text));
                    break;

                case 5:
                    if (checkPalindrome(text)) {
                        System.out.println("It is a Palindrome.");
                    } else {
                        System.out.println("It is not a Palindrome.");
                    }
                    break;

                case 6:
                    findLongest(text);
                    break;

                case 7:
                    System.out.print("Enter new text: ");
                    text = sc.nextLine();
                    System.out.println("Text updated successfully.");
                    break;

                case 8:
                    System.out.println("Thank you for using Text Toolkit. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void countWords(String text) {

        text = text.trim();

        if (text.isEmpty()) {
            System.out.println("Total Words: 0");
        } else {
            String[] words = text.split("\\s+");
            System.out.println("Total Words: " + words.length);
        }
    }

    static void countVowels(String text) {

        int count = 0;
        text = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Total Vowels: " + count);
    }

    static String reverseText(String text) {

        StringBuilder result = new StringBuilder(text.length());

        for (int i = text.length() - 1; i >= 0; i--) {
            result.append(text.charAt(i));
        }

        return result.toString();
    }

    static boolean checkPalindrome(String text) {

        String word = text.toLowerCase().replaceAll("[^a-z0-9]", "");

        if (word.isEmpty()) {
            return false;
        }

        int start = 0;
        int end = word.length() - 1;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    static void findLongest(String text) {

        text = text.trim();

        if (text.isEmpty()) {
            System.out.println("No word found.");
            return;
        }

        String[] words = text.split("\\s+");
        String longest = "";

        for (String word : words) {
            String cleaned = word.replaceAll("[^a-zA-Z0-9]", "");

            if (cleaned.length() > longest.length()) {
                longest = cleaned;
            }
        }

        if (longest.isEmpty()) {
            System.out.println("No word found.");
        } else {
            System.out.println("Longest Word: " + longest);
            System.out.println("Length: " + longest.length());
        }
    }
}
