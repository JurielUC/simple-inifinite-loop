import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    // Create objects here (class connections)
    private static Menu menu = new Menu();
    private static Greeter greeter = new Greeter();
    private static Calculator calculator = new Calculator();
    private static TimeDisplay timeDisplay = new TimeDisplay();
    private static Randomizer randomizer = new Randomizer();

    public static void main(String[] args) {
        while (true) {
            menu.show(); // Display the show function from Menu class
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    handleGreet();
                    break;
                case 2:
                    handleAdd();
                    break;
                case 3:
                    handleTime();
                    break;
                case 4:
                    handleRandom();
                    break;
                case 5:
                    handleFarewell();
                    break;
                case 6:
                    handleSubtract();
                    break;
                case 0:
                    System.out.println("Exit program...");
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ============================
    //      PRIVATE FUNCTIONS
    // ============================

    private static void handleGreet() {
        System.out.println("Enter your name: ");
        sc.nextLine(); // Consume newline
        String name = sc.nextLine();
        greeter.greet(name);
    }

    private static void handleAdd() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Sum = " + calculator.add(a, b));
    }

    private static void handleSubtract() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Difference = " + calculator.subtract(a, b));
    }

    private static void handleTime() {
        timeDisplay.showTime();
    }

    private static void handleRandom() {
        System.out.println("Random Number: " + randomizer.getRandomNumber());
    }

    private static void handleFarewell() {
        System.out.println("Goodbye! (But the loop continues!)");
    }
}
