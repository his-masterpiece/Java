import java.util.*;

public class hangmanGame {
    public static void main(String[] args) {
        int i, flag = 0;
        String input, guess ="";
        Scanner sc = new Scanner(System.in);

        // Define the word to guess (you can make this random later)
        String word = "java"; // Example word

        System.out.println("Welcome to Hangman!");
        System.out.println("The word has " + word.length() + " letters.");

        do {
            System.out.print("\nEnter Your Guess: ");
            input = sc.nextLine();

            // Check if input is valid (single character)
            if (input.length() != 1) {
                System.out.println("Please enter only one letter.");
                continue;
            }

            for (i = 0; i < word.length(); i++) {
                if (word.charAt(i) == input.charAt(0)) {
                    flag = 1;
                    break; // Found the letter, no need to continue checking
                }
            }

            if (flag == 1) {
                System.out.println("This letter is present in the word");
            } else {
                System.out.println("This letter is not present in the word");
            }

            System.out.print("Do you want to guess again (y/n): ");
            guess = sc.nextLine();
            flag = 0; // Reset flag for next iteration

        } while (guess.equals("y") || guess.equals("Y"));

        sc.close();
        System.out.println("Thanks for playing!");
    }
}
