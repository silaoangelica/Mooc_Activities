package RecipeSearchV1;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<Recipes> recipeList;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.recipeList = new ArrayList<>();
    }

    public void start() {
        System.out.println("File to read: ");
        String fileName = scanner.nextLine();

        loadRecipes(fileName);

        while (true) {
            System.out.println("Commands: list, stop");
            System.out.print("Command: ");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("stop")) {
                break;
            } else if (command.equalsIgnoreCase("list")) {
                printRecipes();
            } else {
                System.out.println("Unknown command.");
            }
        }
    }

    private void loadRecipes(String fileName) {
        try (Scanner fileScan = new Scanner(Paths.get(fileName))) {
            while (fileScan.hasNextLine()) {
                String name = fileScan.nextLine();
                if (name.trim().isEmpty()) {
                    continue;
                }

                int time = Integer.parseInt(fileScan.nextLine());
                ArrayList<String> ingredients = new ArrayList<>();

                while (fileScan.hasNextLine()) {
                    String ingredient = fileScan.nextLine();
                    if (ingredient.isEmpty()) {
                        break;
                    }
                    ingredients.add(ingredient);
                }

                Recipes recipe = new Recipes(name, time, ingredients);
                recipeList.add(recipe);
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private void printRecipes() {
        for (Recipes recipe : recipeList) {
            System.out.println(recipe);
        }
    }
}
