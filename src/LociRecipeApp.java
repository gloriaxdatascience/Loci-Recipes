import java.util.*;

public class LociRecipeApp {
    private List<Recipe> recipes;
    private List<Journey> journeys;
    private Set<Location> universityLocations;
    private Scanner scanner;

    public LociRecipeApp() {
        this.recipes = new ArrayList<>();
        this.journeys = new ArrayList<>();
        this.universityLocations = new LinkedHashSet<>();
        this.scanner = new Scanner(System.in);
        initializeUniversityLocations();
        //loadRecipes();
    }

    private void initializeUniversityLocations() {
        universityLocations.add(new Location("Library", "The library building with study areas", "Door thick as a vault", 1));
        universityLocations.add(new Location("Campus 3", "Hub for student activities and dining", "Clock tower", 2));
        universityLocations.add(new Location("Sand volleyball court", "Laboratory and lecture halls", "Modern glass facade", 3));
        universityLocations.add(new Location("Dormitory", "Computer labs and workshops", "Red brick building", 4));
        universityLocations.add(new Location("Building 2", "Gymnasium and fitness facilities", "Large dome roof", 5));
        universityLocations.add(new Location("Building 40", "Creative studios and galleries", "Colorful murals outside", 6));
        universityLocations.add(new Location("Cafeteria", "Main dining hall", "Large windows facing courtyard", 7));
        universityLocations.add(new Location("Mensa", "Main auditorium for large classes", "Steep seating arrangement", 8));
        universityLocations.add(new Location("Campus 2", "Rows of desktop computers", "Blue carpeted floors", 9));
        universityLocations.add(new Location("Campus Garden", "Peaceful outdoor study area", "Central fountain", 10));
        universityLocations.add(new Location("International Office", "Student services and offices", "Formal entrance with columns", 11));
        universityLocations.add(new Location("Bicycle parking Lot", "Main vehicle entrance to campus", "Security booth at entrance", 12));
    }

    public void run() {
        System.out.println("Welcome to the Method of Loci Recipe Memorization App!");
        System.out.println("Learn recipes using the ancient memory palace technique!\n");

        while (true) {
            displayMainMenu();
            int choice = getChoice();

            switch (choice) {
                case 1 -> createNewRecipe();
                case 2 -> createMemoryJourney();
                case 3 -> testMemory();
                case 4 -> viewRecipes();
                case 5 -> viewJourneys();
                case 6 -> viewUniversityMap();
                case 7 -> {
                    System.out.println("Thanks for using the Loci Recipe App!");
                    //saveRecipes();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("LOCI RECIPE MEMORIZATION APP");
        System.out.println("=".repeat(50));
        System.out.println("1.Create New Recipe");
        System.out.println("2.Create Memory Journey");
        System.out.println("3.Test Memory");
        System.out.println("4.View All Recipes");
        System.out.println("5.View All Journeys");
        System.out.println("6.View University Map");
        System.out.println("7.Exit");
        System.out.print("\nChoose an option (1-7): ");
    }

    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void createNewRecipe() {
        System.out.println("\nCREATE NEW RECIPE");
        System.out.println("-".repeat(30));

        System.out.print("Recipe name: ");
        String name = scanner.nextLine();

        System.out.print("Cuisine type: ");
        String cuisine = scanner.nextLine();

/*        System.out.print("Difficulty (1-5): ");
        int difficulty = getChoice();
        if (difficulty < 1 || difficulty > 5) difficulty = 3;*/

        System.out.print("Cooking instructions: ");
        String instructions = scanner.nextLine();

        Recipe recipe = new Recipe(name, instructions, cuisine);

        System.out.println("\nNow add ingredients (press Enter with empty ingredient to finish):");
        while (true) {
            System.out.print("Ingredient name: ");
            String ingredient = scanner.nextLine().trim();
            if (ingredient.isEmpty()) break;

            System.out.print("Quantity: ");
            String quantity = scanner.nextLine();

            System.out.print("Visual description (how you'll remember it): ");
            String visual = scanner.nextLine();

            recipe.addIngredient(new VisualCue(ingredient, quantity, visual));
            System.out.println("Added: " + quantity + " " + ingredient);
        }

        recipes.add(recipe);
        System.out.println("\nRecipe '" + name + "' created successfully!");
    }

    private void createMemoryJourney() {
        if (recipes.isEmpty()) {
            System.out.println("No recipes available. Create a recipe first!");
            return;
        }

        System.out.println("\nCREATE MEMORY JOURNEY");
        System.out.println("-".repeat(30));

        // Select recipe
        System.out.println("Available recipes:");
        for (int i = 0; i < recipes.size(); i++) {
            System.out.printf("%d. %s (%d ingredients)\n",
                    i + 1, recipes.get(i).getName(),
                    recipes.get(i).getIngredients().size());
        }

        System.out.print("Select recipe (1-" + recipes.size() + "): ");
        int recipeIndex = getChoice() - 1;
        if (recipeIndex < 0 || recipeIndex >= recipes.size()) {
            System.out.println("Invalid selection!");
            return;
        }

        Recipe selectedRecipe = recipes.get(recipeIndex);

        System.out.print("Journey name: ");
        String journeyName = scanner.nextLine();

        Journey journey = new Journey(journeyName);

        // Add locations for the recipe
        List<Location> availableLocations = new ArrayList<>(universityLocations);
        int ingredientCount = selectedRecipe.getIngredients().size();

        System.out.printf("\nYou need %d locations for %d ingredients.\n",
                ingredientCount, ingredientCount);
        System.out.println("Available university locations:");

        for (int i = 0; i < availableLocations.size(); i++) {
            System.out.printf("%s\n", availableLocations.get(i));
        }

        System.out.println("\nSelect " + ingredientCount + " locations (enter numbers separated by spaces):");
        String[] selections = scanner.nextLine().split("\\s+");

        for (String selection : selections) {
            try {
                int index = Integer.parseInt(selection) - 1;
                if (index >= 0 && index < availableLocations.size()) {
                    journey.addLocation(availableLocations.get(index));
                }
            } catch (NumberFormatException e) {
                // Skip invalid numbers
            }
        }

        journey.setRecipe(selectedRecipe);
        journeys.add(journey);

        System.out.println("\nMemory journey created successfully!");
        System.out.println("Your ingredients have been associated with the selected locations.");

        // Show the created journey
        journey.displayJourney();
    }

    private void testMemory() {
        if (journeys.isEmpty()) {
            System.out.println("No memory journeys available. Create a journey first!");
            return;
        }

        System.out.println("\nMEMORY TEST");
        System.out.println("-".repeat(30));

        System.out.println("Available journeys:");
        for (int i = 0; i < journeys.size(); i++) {
            Journey j = journeys.get(i);
            System.out.printf("%d. %s", i + 1, j.getRouteName());
            if (j.getAssociatedRecipe() != null) {
                System.out.printf(" (Recipe: %s)", j.getAssociatedRecipe().getName());
            }
            System.out.println();
        }

        System.out.print("Select journey to test (1-" + journeys.size() + "): ");
        int journeyIndex = getChoice() - 1;
        if (journeyIndex < 0 || journeyIndex >= journeys.size()) {
            System.out.println("Invalid selection!");
            return;
        }

        Journey selectedJourney = journeys.get(journeyIndex);
        boolean passed = selectedJourney.testMemory(scanner);

        if (passed) {
            System.out.println("Great job! You're mastering the method of loci!");
        } else {
            System.out.println("Keep practicing! The memory palace technique takes time to master.");
        }
    }

    private void viewRecipes() {
        if (recipes.isEmpty()) {
            System.out.println("No recipes available.");
            return;
        }

        System.out.println("\nALL RECIPES");
        System.out.println("-".repeat(30));

/*        // Sort recipes by difficulty
        List<Recipe> sortedRecipes = new ArrayList<>(recipes);
        sortedRecipes.sort(new RecipeDifficultyComparator());*/

        for (Recipe recipe : recipes) {
            recipe.displayInfo();
            System.out.println("Ingredients:");
            for (VisualCue ingredient : recipe.getIngredients()) {
                System.out.println("  • " + ingredient);
            }
        }
    }

    private void viewJourneys() {
        if (journeys.isEmpty()) {
            System.out.println("No memory journeys available.");
            return;
        }

        System.out.println("\nALL MEMORY JOURNEYS");
        System.out.println("-".repeat(30));

        for (Journey journey : journeys) {
            journey.displayJourney();
        }
    }

    private void viewUniversityMap() {
        System.out.println("\nUNIVERSITY LOCATION MAP");
        System.out.println("-".repeat(30));
        System.out.println("Available locations for your memory palace:");

        for (Location location : universityLocations) {
            System.out.println(location);
        }

        System.out.println("\nMaximum locations allowed: 12");
        System.out.println("These locations form your memory palace route!");
    }

    public static void main(String[] args) {
        new LociRecipeApp().run();
    }
}