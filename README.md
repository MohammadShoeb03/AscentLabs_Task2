# Text Toolkit

- Takes text input from the user and runs a menu-driven loop for different string operations.
- Counts words and characters (both with and without spaces).
- Reverses the text and checks if it is a palindrome (ignoring case, spaces, and symbols).
- Counts vowels and consonants while ignoring digits and symbols.
- Converts the text to uppercase and lowercase, and lets you enter new text anytime.
- Handles invalid menu choices without crashing the program.

## Concepts Used
Java, `Scanner`, `String`, `StringBuilder`, loops, `switch`, conditionals, and helper methods.

## Challenge Faced
Using `nextInt()` for the menu choice left the Enter key in the input buffer, which skipped the next `nextLine()` call when changing text. Adding an extra `sc.nextLine()` right after `sc.nextInt()` fixed it. I also used `StringBuilder` for reversing text and cleaning the palindrome string instead of concatenating with `+` inside a loop. Later, I want to add a search-and-replace feature and an option to remove extra spaces.
