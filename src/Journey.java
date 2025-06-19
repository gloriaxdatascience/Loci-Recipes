import java.util.*;

class Journey {
    private String routeName;
    private List<Location> locations;
    private Map<Location, VisualCue> memoryMap;
    private Recipe associatedRecipe;

    public Journey(String routeName) {
        this.routeName = routeName;
        this.locations = new ArrayList<>();
        this.memoryMap = new HashMap<>();
    }

    public void setRecipe(Recipe recipe) {
        this.associatedRecipe = recipe;
        createMemoryAssociations();
    }

    public void addLocation(Location location) {
        if (locations.size() < 12) {
            locations.add(location);
        } else {
            System.out.println("Maximum 12 locations allowed!");
        }
    }

    private void createMemoryAssociations() {
        if (associatedRecipe == null) return;

        List<VisualCue> ingredients = associatedRecipe.getIngredients();
        Collections.shuffle(locations); // Randomize for better memory encoding

        for (int i = 0; i < Math.min(ingredients.size(), locations.size()); i++) {
            Location loc = locations.get(i);
            VisualCue cue = ingredients.get(i);
            cue.setAssociatedLocation(loc);
            memoryMap.put(loc, cue);
        }

        // Sort locations back by order for consistent journey
        //locations.sort(new LocationComparator());
        Collections.sort(locations);
    }

    public void displayJourney() {
        System.out.println("\n=== Memory Journey: " + routeName + " ===");
        if (associatedRecipe != null) {
            System.out.println("Recipe: " + associatedRecipe.getName());
        }

        for (Location location : locations) {
            System.out.println(location);
            VisualCue cue = memoryMap.get(location);
            if (cue != null) {
                System.out.println(cue);
            }
        }
    }

    public boolean testMemory(Scanner scanner) {
        if (associatedRecipe == null || memoryMap.isEmpty()) {
            System.out.println("No recipe associated with this journey!");
            return false;
        }

        System.out.println("\nMEMORY TEST: " + associatedRecipe.getName());
        System.out.println("I'll show you locations. Try to remember the associated ingredient!\n");

        int correct = 0;
        List<Location> testLocations = new ArrayList<>(locations);
        Collections.shuffle(testLocations);

        for (Location location : testLocations) {
            VisualCue expectedCue = memoryMap.get(location);
            if (expectedCue == null) continue;

            System.out.println("Location: " + location.getName());
            System.out.println("" + location.getDescription());
            System.out.println("Landmark: " + location.getLandmark());
            System.out.print("\nWhat ingredient do you associate with this location? ");

            String userAnswer = scanner.nextLine().trim().toLowerCase();
            String correctAnswer = expectedCue.getIngredient().toLowerCase();

            if (userAnswer.equals(correctAnswer)) {
                //if (userAnswer.contains(correctAnswer) || correctAnswer.contains(userAnswer)) {
                System.out.println("Correct! " + expectedCue.getQuantity() + " " + expectedCue.getIngredient());
                System.out.println("Visual cue: " + expectedCue.getVisualDescription());
                correct++;
            } else {
                System.out.println("Incorrect. The answer was: " + expectedCue.getQuantity() + " " + expectedCue.getIngredient());
                System.out.println("Visual cue: " + expectedCue.getVisualDescription());
            }
            System.out.println("-".repeat(50));
        }

        double percentage = (double) correct / memoryMap.size() * 100;
        System.out.printf("\nTest Results: %d/%d correct (%.1f%%)\n",
                correct, memoryMap.size(), percentage);
        return percentage >= 70;
    }

    public String getRouteName() { return routeName; }
    public List<Location> getLocations() { return new ArrayList<>(locations); }
    public Recipe getAssociatedRecipe() { return associatedRecipe; }
}

// Comparator for sorting locations by order
/*class LocationComparator implements Comparator<Location> {
    @Override
    public int compare(Location l1, Location l2) {
        return Integer.compare(l1.getOrder(), l2.getOrder());
    }
}*/

/*// Comparator for sorting recipes by difficulty
class RecipeDifficultyComparator implements Comparator<Recipe> {
    @Override
    public int compare(Recipe r1, Recipe r2) {
        return Integer.compare(r1.getDifficulty(), r2.getDifficulty());
    }
}*/