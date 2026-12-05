import java.util.*;

public class Library {
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {
        this.catalog = new HashMap<>();
        this.members = new HashMap<>();
        this.borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {
        if (item == null) throw new IllegalArgumentException("Item cannot be null.");
        if (catalog.containsKey(item.getId()))
            throw new IllegalArgumentException("Item id already exists.");
        catalog.put(item.getId(), item);
    }

    public void addMember(Member m) {
        if (m == null) throw new IllegalArgumentException("Member cannot be null.");
        if (members.containsKey(m.getMemberId()))
            throw new IllegalArgumentException("Member id already exists.");
        members.put(m.getMemberId(), m);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null)
            throw new LibraryException("Member " + memberId + " not found.");

        LibraryItem item = catalog.get(itemId);
        if (item == null)
            throw new LibraryException("Item " + itemId + " not found.");

        if (item.isBorrowed())
            throw new LibraryException("item " + itemId + " is already out.");

        if (!member.canBorrowMore())
            throw new LibraryException("Member " + memberId + " has reached their borrowing limit.");

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null)
            throw new LibraryException("Member " + memberId + " not found.");

        LibraryItem item = catalog.get(itemId);
        if (item == null)
            throw new LibraryException("Item " + itemId + " not found.");

        if (!member.holdsItem(item))
            throw new LibraryException("Member " + memberId + " does not hold item " + itemId + ".");

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);
    }

    // Polymorphism: no instanceof here
    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void printReport() {
        System.out.println("---------- REPORT ----------");
        System.out.println("Total items    : " + catalog.size());
        System.out.println("Currently out  : " + borrowedIds.size());
        System.out.println("Borrowed ids   : " + borrowedIds);

        // Count by type - OK to use getType() polymorphically (NOT instanceof)
        Map<String, Integer> byType = new TreeMap<>();
        for (LibraryItem item : catalog.values()) {
            byType.merge(item.getType(), 1, Integer::sum);
        }
        System.out.println("Items by type  : " + byType);
        System.out.println("Total created  : " + LibraryItem.getTotalItemsCreated());
        System.out.println("---------------------------");
    }

    // ====== BONUS ======
    public void searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Invalid keyword.");
            return;
        }
        String k = keyword.toLowerCase();
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().toLowerCase().contains(k)) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No items matched \"" + keyword + "\".");
    }

    public void listAvailableOnly() {
        boolean any = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                any = true;
            }
        }
        if (!any) System.out.println("No available items.");
    }

    // Getters used by Main to check existence
    public LibraryItem getItem(String id) { return catalog.get(id); }
    public Member getMember(String id) { return members.get(id); }
    public Map<String, LibraryItem> getCatalog() { return catalog; }
}