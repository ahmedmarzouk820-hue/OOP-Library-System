import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems;

    public Member(String memberId, String name, int maxAllowed) {
        if (memberId == null || memberId.trim().isEmpty())
            throw new IllegalArgumentException("Member id cannot be empty.");
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        if (maxAllowed <= 0)
            throw new IllegalArgumentException("maxAllowed must be positive.");
        this.memberId = memberId;
        this.name = name;
        this.maxAllowed = maxAllowed;
        this.borrowedItems = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty())
            throw new IllegalArgumentException("Member id cannot be empty.");
        this.memberId = memberId;
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name;
    }

    public int getMaxAllowed() { return maxAllowed; }
    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0)
            throw new IllegalArgumentException("maxAllowed must be positive.");
        this.maxAllowed = maxAllowed;
    }

    public int getBorrowedCount() { return borrowedItems.size(); }

    public boolean canBorrowMore() { return borrowedItems.size() < maxAllowed; }

    // Helpers used by Library
    public void addBorrowedItem(LibraryItem item) {
        if (item == null) throw new IllegalArgumentException("Item cannot be null.");
        borrowedItems.add(item);
    }

    public boolean removeBorrowedItem(LibraryItem item) {
        return borrowedItems.remove(item);
    }

    public boolean holdsItem(LibraryItem item) {
        return borrowedItems.contains(item);
    }

    @Override
    public String toString() {
        return memberId + " - " + name + " (" + getBorrowedCount() + "/" + maxAllowed + ")";
    }
}