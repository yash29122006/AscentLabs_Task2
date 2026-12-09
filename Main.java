import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();

        String reverse = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reverse = reverse + s.charAt(i);
        }
        System.out.println("Reversed: " + reverse);

        String clean = s.replace(" ", "").toLowerCase();

        if (clean.equals(reverse.replace(" ", "").toLowerCase())) {
            System.out.println("Palindrome: True");
        } else {
            System.out.println("Palindrome: False");
        }

        int vowels = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));

            if (c == 'a' || c == 'e' || c == 'i' ||
                    c == 'o' || c == 'u') {
                vowels++;
            }
        }

        System.out.println("Vowels: " + vowels);

        String[] words = s.split(" ");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Longest word: " + longest);

        sc.close();
    }
}