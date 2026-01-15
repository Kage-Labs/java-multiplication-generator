class MultiplicationTable {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n--- MULTIPLICATION TABLE ---");

            System.out.print("Enter a number: ");
            int num = scanner.nextInt();

            for (int count = 1; count <= 10; count++) {
                System.out.println(num + " x " + count + " = " + (num * count));
            }

            // Input validation loop
            while (true) {
                System.out.print("\nDo you want to enter another number? (y/n): ");
                choice = scanner.next();

                if (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("n")) {
                    break; // valid input → exit validation loop
                } else {
                    System.out.println("Inappropriate input, try again.");
                }
            }

        } while (choice.equalsIgnoreCase("y"));

        System.out.println("Program ended. Thank you!");
    }
}
