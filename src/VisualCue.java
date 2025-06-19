class VisualCue {
    private String ingredient;
    private String quantity;
    private String visualDescription;
    private Location associatedLocation;

    public VisualCue(String ingredient, String quantity, String visualDescription) {
        this.ingredient = ingredient;
        this.quantity = quantity;
        this.visualDescription = visualDescription;
    }

    public String getIngredient() { return ingredient; }
    public String getQuantity() { return quantity; }
    public String getVisualDescription() { return visualDescription; }
    //public Location getAssociatedLocation() { return associatedLocation; }

    public void setAssociatedLocation(Location location) {
        this.associatedLocation = location;
    }

/*    public void setVisualDescription(String visualDescription) {
        this.visualDescription = visualDescription;
    }*/

    @Override
    public String toString() {
        return String.format("%s %s - %s", quantity, ingredient, visualDescription);
    }
}
