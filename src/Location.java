//import java.util.Objects;

class Location implements Comparable<Location> {
    private String name;
    private String description;
    private String landmark;
    private int order;

    public int compareTo(Location l){
        return Integer.compare(this.order, l.getOrder());
    }

    public Location(String name, String description, String landmark, int order) {
        this.name = name;
        this.description = description;
        this.landmark = landmark;
        this.order = order;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLandmark() { return landmark; }
    public int getOrder() { return order; }

/*
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
*/

    @Override
    public String toString() {
        return String.format("Stop %d: %s - %s (Landmark: %s)",
                order, name, description, landmark);
    }

/*    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Location location = (Location) obj;
        return Objects.equals(name, location.name);
    }*/
    @Override
    public boolean equals(Object aLocation){
        Location other = (Location) aLocation;
        return name.equals(other.getName());
    }

    @Override
    public int hashCode() {
        //return Objects.hash(name);
        return name.hashCode();
    }
}
