import java.util.Date;

abstract class MemoryTechnique {
    protected String name;
    protected Date createdDate;

    public MemoryTechnique(String name) {
        this.name = name;
        this.createdDate = new Date();
    }

    public abstract void displayInfo();
    //public abstract boolean test();

    // Getters
    public String getName() { return name; }
    //public Date getCreatedDate() { return createdDate; }
}
