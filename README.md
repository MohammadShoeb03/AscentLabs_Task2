# Text Toolkit

- Takes text input from the user and provides a menu for different text operations.
- Counts the total number of words and characters.
- Reverses the entered text.
- Checks whether the text is a palindrome, ignoring case, spaces, and special characters.
- Counts vowels in the given text.
- Finds and displays the longest word.
- Allows users to enter new text without restarting the program.
- Handles invalid menu inputs and choices.

## Concepts Used

Java, `Scanner`, `String`, `StringBuilder`, loops, `switch`, conditional statements, and user-defined methods.

## Challenge Faced

One challenge I faced was handling user input using `nextInt()` and `nextLine()`. After entering the menu choice, the leftover newline caused the next text input to be skipped. I fixed this by adding an extra `sc.nextLine()` after `sc.nextInt()`.

In the future, I would like to add features like consonant counting, uppercase and lowercase conversion, and search and replace.
