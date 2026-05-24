//Klass för books
package projekt.se;

public class Books extends Publications {
    protected String author;
    protected String genre;
    protected int pages;
//Konstruktor 
    public Books(String id, String Title, boolean isAvailable, String author, String genre, int pages) {
        super(id, Title, isAvailable);
        this.author = author;
        this.genre = genre;
        this.pages = pages;
    }


    public String getAuthor() { 
        return author; 
    }
    public void setAuthor(String author) { 
        this.author = author; 
    }

    public String getGenre() { 
        return genre; 
    }
    public void setGenre(String genre) { 
        this.genre = genre; 
    }

    public int getPages() { 
        return pages; 
    }
    public void setPages(int pages) { 
        this.pages = pages; 
    }

    @Override
    public String toString() {
        return "Bok: " + Title + " | Författare: " + author + " | Genre: " + genre + " | Sidor: " + pages + " | Tillgänglig: " + isAvailable;
    }
}
    

