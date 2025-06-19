import java.util.ArrayList;
import java.util.List;

class Recipe extends MemoryTechnique {
    private List<VisualCue> ingredients;
    private String instructions;
    private String cuisine;
    //private int difficulty;

    public Recipe(String name, String instructions, String cuisine) {
        super(name);
        this.instructions = instructions;
        this.cuisine = cuisine;
        //this.difficulty = difficulty;
        this.ingredients = new ArrayList<>();
    }

    public void addIngredient(VisualCue ingredient) {
        ingredients.add(ingredient);
    }

    public List<VisualCue> getIngredients() { return new ArrayList<>(ingredients); }
/*    public String getInstructions() { return instructions; }
    public String getCuisine() { return cuisine;}
    public int getDifficulty() { return difficulty; }*/

    @Override
    public void displayInfo() {
        System.out.println("\n=== " + name + " ===");
        System.out.println("Cuisine: " + cuisine);
        //System.out.println("Difficulty: " + difficulty + "/5");
        System.out.println("Ingredients: " + ingredients.size());
        System.out.println("Instructions: " + instructions);
        System.out.println("Created: " + createdDate);
    }

/*    @Override
    public boolean test() {
        // This will be implemented in the Journey class
        return true;
    }*/
}