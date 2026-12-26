# Task 2 – Text Toolkit | Java Programming Internship

A menu-driven Java-based **Text Toolkit** developed as part of my Java Programming Internship at Ascent Labs.

This program performs different string operations on user-provided text using Java's built-in String methods, loops, conditional statements, and user-defined methods.

## Features

The program provides an interactive menu with the following operations:

1. **Reverse a String**
   - Reverses the entered sentence character by character.

2. **Palindrome Checker**
   - Checks whether the entered text is a palindrome.
   - Ignores spaces, punctuation, and case differences while checking.
   - Example: `Never odd, or even!` → Palindrome: True.

3. **Vowel Counter**
   - Counts the total number of vowels (a, e, i, o, u) in the sentence.
   - Handles both uppercase and lowercase characters.

4. **Longest Word Finder**
   - Identifies and displays the longest word in the entered sentence.
   - Handles multiple spaces and empty input.

5. **Exit**
   - Allows users to exit the program.
   - The menu continues running until the user selects Exit.

## Technologies Used

- Java
- Java String Manipulation
- Scanner Class
- User-Defined Methods
- While Loop
- For Loop
- Switch Statement
- Conditional Statements
- Regular Expressions

## How to Run

1. Clone this repository:

   ```bash
   git clone <repository-url>
   ```

2. Navigate to the project directory:

   ```bash
   cd Task-2-Text-Toolkit
   ```

3. Compile the Java program:

   ```bash
   javac Main.java
   ```

4. Run the program:

   ```bash
   java Main
   ```

5. Select an operation from the menu and enter your text when prompted.

## Sample Execution

**Palindrome Checker**

```text
===== TEXT TOOLKIT =====
1. Reverse String
2. Check Palindrome
3. Count Vowels
4. Find Longest Word
5. Exit

Enter your choice: 2
Enter a sentence: Never odd, or even!

Palindrome: True
```

**Longest Word Finder**

```text
Enter your choice: 4
Enter a sentence: Java     is    powerful

Longest word: powerful
```

## Concepts Implemented

- String manipulation using `charAt()`, `length()`, `split()`, `replaceAll()`, `trim()`, and `equals()`.
- Character handling using `Character.toLowerCase()`.
- Regular expressions for removing punctuation and special characters.
- Modular programming using separate user-defined methods.
- Menu-driven programming using `while` and `switch`.
- Input validation and edge-case handling.

## Skills Gained

- Improved understanding of Java String handling.
- Writing modular and reusable code.
- Implementing menu-driven programs.
- Handling punctuation, whitespace, and empty input.
- Debugging and improving program logic.
- Applying loops and conditional statements to solve practical problems.

## Learning Outcome

This task helped me understand how to structure a Java application using separate methods and a menu-driven approach. I also learned to handle edge cases such as punctuation, extra spaces, and empty input, making the program more reliable and user-friendly.

---

**Internship:** Java Programming Internship – Ascent Labs

**Task:** 02 – Text Toolkit
