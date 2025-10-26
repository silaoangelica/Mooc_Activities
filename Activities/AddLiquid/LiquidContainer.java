package AddLiquid;

import java.util.Scanner;

public class LiquidContainer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int first = 0;
        int second = 0;

        while (true) {

            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");

            String input = scanner.nextLine();

            if (input.isEmpty()) {
                break;
            }

            if (input.equalsIgnoreCase("quit")) {
                break;
            }

            String[] parts = input.split(" ");

            if (parts.length >= 2) {
                String commandString = parts[0];
                int commandAmount = Integer.valueOf(parts[1]);

                if (commandString.equalsIgnoreCase("add")) {
                    if (commandAmount > 0) {
                        first = first + commandAmount;
                        if (first > 100) {
                            first = 100;
                        }
                    }
                } else if (commandString.equalsIgnoreCase("move")) {
                    if (commandAmount > 0) {
                        int actualMove = Math.min(commandAmount, first);
                        first -= actualMove;
                        second += actualMove;
                        if (second > 100) {
                            second = 100;
                        }
                    }
                } else if (commandString.equals("remove")) {
                    if (commandAmount > 0) {
                        second -= commandAmount;
                        if (second < 0) {
                            second = 0;
                        }
                    }

                }

            } else {
                System.out.println("Please use proper format. \n");
            }

        }

    }

}
