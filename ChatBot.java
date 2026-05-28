import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ChatBot: Hello! Type 'bye' to exit.");

        while (true) {

            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.equals("hi") || input.equals("hello")) {
                System.out.println("ChatBot: Hello there!");
            }

            else if (input.equals("how are you")) {
                System.out.println("ChatBot: I am fine!");
            }

            else if (input.equals("what is your name")) {
                System.out.println("ChatBot: I am a Rule-Based ChatBot.");
            }

            else if (input.equals("bye")) {
                System.out.println("ChatBot: Goodbye!");
                break;
            }

            else {
                System.out.println("ChatBot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}