import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RecipeSearch rs = new RecipeSearch();
        RecipeSearch.UserInterface ui = rs.new UserInterface(scanner);
        ui.start();
    }

    // ✅ Inner class Recipe
    public class Recipe {
        private String name;
        private int time;
        private List<String> ingredients;

        public Recipe(String name, int time, List<String> ingredients) {
            this.name = name;
            this.time = time;
            this.ingredients = ingredients;
        }

        public String getName() {
            return name;
        }

        public int getTime() {
            return time;
        }

        public List<String> getIngredients() {
            return ingredients;
        }

        @Override
        public String toString() {
            return name + ", cooking time: " + time;
        }
    }

    // ✅ Inner class UserInterface
    public class UserInterface {

        private Scanner scanner;
        private List<Recipe> recipes;  // now we store Recipe objects

        public UserInterface(Scanner scanner) {
            this.scanner = scanner;
            this.recipes = new ArrayList<>();
        }

        public void start() {
            System.out.println("File to read: ");
            String input = scanner.nextLine();

            // read file & build Recipe objects
            try (Scanner fileInput = new Scanner(Paths.get(input))) {
                while (fileInput.hasNextLine()) {
                    String name = fileInput.nextLine();
                    if (name.isEmpty()) continue; // skip blank lines

                    int time = Integer.parseInt(fileInput.nextLine());
                    List<String> ingredients = new ArrayList<>();

                    while (fileInput.hasNextLine()) {
                        String line = fileInput.nextLine();
                        if (line.isEmpty()) break; // end of this recipe
                        ingredients.add(line);
                    }

                    recipes.add(new Recipe(name, time, ingredients));
                }
            } catch (Exception e) {
                System.out.println("Invalid file name.");
            }

            // main loop for commands
            while (true) {
                System.out.println("Enter command: ");
                String command = scanner.nextLine();

                if (command.equalsIgnoreCase("stop")) {
                    break;
                } else if (command.equalsIgnoreCase("list")) {
                    System.out.println("Recipes:");
                    for (Recipe r : recipes) {
                        System.out.println(r);
                    }
                } else if (command.equalsIgnoreCase("find name")) {
                    System.out.println("Searched word: ");
                    String keyword = scanner.nextLine();
                    for (Recipe r : recipes) {
                        if (r.getName().toLowerCase().contains(keyword.toLowerCase())) {
                            System.out.println(r);
                        }
                    }
                } else if (command.equalsIgnoreCase("find cooking time")) {
                    System.out.println("Max cooking time:");
                    int maxTime = Integer.parseInt(scanner.nextLine());
                    for (Recipe r : recipes) {
                        if (r.getTime() <= maxTime) {
                            System.out.println(r);
                        }
                    }
                } else if (command.equalsIgnoreCase("find ingredient")) {
                    System.out.println("Ingredient: ");
                    String ingredient = scanner.nextLine();
                    for (Recipe r : recipes) {
                        if (r.getIngredients().contains(ingredient)) {
                            System.out.println(r);
                        }
                    }
                } else {
                    System.out.println("Unknown command");
                }
            }
        }
    }
}
 