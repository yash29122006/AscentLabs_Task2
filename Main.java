import java.util.Scanner;

public class Main {

    public static void reverseString(String s) {
        String reverse = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            reverse += s.charAt(i);
        }

        System.out.println("Reversed: " + reverse);
    }

    public static void checkPalindrome(String s) {
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String reverse = "";

        for (int i = clean.length() - 1; i >= 0; i--) {
            reverse += clean.charAt(i);
        }

        if (clean.equals(reverse)) {
            System.out.println("Palindrome: True");
        } else {
            System.out.println("Palindrome: False");
        }
    }

    public static void countVowels(String s) {
        int vowels = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));

            if (c == 'a' || c == 'e' || c == 'i' ||
                c == 'o' || c == 'u') {
                vowels++;
            }
        }

        System.out.println("Vowels: " + vowels);
    }

    public static void longestWord(String s) {

        if (s.trim().isEmpty()) {
            System.out.println("Longest word: No words found");
            return;
        }

        String[] words = s.trim().split("\\s+");

        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Longest word: " + longest);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n      TEXT TOOLKIT");
            System.out.println("1. Reverse String");
            System.out.println("2. Check Palindrome");
            System.out.println("3. Count Vowels");
            System.out.println("4. Find Longest Word");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice;

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                continue;
            }

            if (choice == 5) {
                System.out.println("Exit from text toolkit");
                break;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Try again.");
                continue;
            }

            System.out.print("Enter a sentence: ");
            String s = sc.nextLine();

            switch (choice) {

                case 1:
                    reverseString(s);
                    break;

                case 2:
                    checkPalindrome(s);
                    break;

                case 3:
                    countVowels(s);
                    break;

                case 4:
                    longestWord(s);
                    break;
            }
        }

        sc.close();
    }
}