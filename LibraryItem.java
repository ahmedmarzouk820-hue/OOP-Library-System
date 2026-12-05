public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed;
    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    public LibraryItem(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
        this.title = title;
        this.id = "ITEM-" + nextNumber;
        nextNumber++;
        totalItemsCreated++;
        this.borrowed = false;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isBorrowed() { return borrowed; }
    public static int getTotalItemsCreated() { return totalItemsCreated; }

    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
        this.title = title;
    }

    // borrowed changed only via markBorrowed/markReturned
    public void markBorrowed() { this.borrowed = true; }
    public void markReturned() { this.borrowed = false; }

    public void displayInfo() {
        System.out.println(getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days"
                + " | " + (isBorrowed() ? "OUT" : "available"));
    }

    public abstract int getLoanPeriodDays();
    public abstract String getType();
}