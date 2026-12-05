public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int issueNumber) {
        super(title);
        if (issueNumber <= 0)
            throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0)
            throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLoanPeriodDays() { return 7; }

    @Override
    public String getType() { return "Magazine"; }
}