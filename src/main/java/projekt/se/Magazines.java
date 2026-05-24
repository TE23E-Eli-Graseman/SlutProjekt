   //Klass för tidningarna 
   
   package projekt.se;
    
    public class Magazines extends Publications {
    protected int issueNumber;
    protected String category;
    protected int publishedYear;

    public Magazines(String id, String Title, boolean isAvailable, int issueNumber, String category, int publishedYear) {
        super(id, Title, isAvailable);
        this.issueNumber = issueNumber;
        this.category = category;
        this.publishedYear = publishedYear;
    }

    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int issueNumber) { this.issueNumber = issueNumber; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }

    @Override
    public String toString() {
        return "Tidning: " + Title + " | Nummer: " + issueNumber + " | Kategori: " + category + " | År: " + publishedYear + " | Tillgänglig: " + isAvailable;
    }
}

