
  //Eli Graseman program för bibliotekssystemet
 
package projekt.se;



import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kong.unirest.Unirest;

public class Main {


    // skapa variabler för klassen att använda
    static ArrayList<Books> bookList = new ArrayList<>();
    static ArrayList<Magazines> magazineList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static final String BASE_URL = "http://10.151.168.5:3132";


    public static void main(String[] args) {
        int val = 0;
        while (val != 6) {
            printMenu();
            try {
                val = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Det där var inte en siffra va...");
                continue;
            }
            // Smidigit sätt istället för massa if satser fixat alternativen
            switch (val) {
                case 1 -> fetchBooks();
                case 2 -> fetchMagazines();
                case 3 -> printAll();
                case 4 -> addBook();
                case 5 -> addMagazine();
                case 6 -> System.out.println("Hejdå då!");
                default -> System.out.println("Hmm det alternativet finns inte, försök igen");
            }
        }
    }
    // Meny
    static void printMenu() {
        System.out.println("vad vill du göra?");
        System.out.println("1. Hämta böcker från servern");
        System.out.println("2. Hämta magaizine från servern");
        System.out.println("3. Visa det vi har hämtat");
        System.out.println("4. Lägg till en egen bok");
        System.out.println("5. Lägg till ett eget magazine");
        System.out.println("6. Avsluta");
        System.out.print("Ditt val: ");
    }

    //Metoder som hämtar böcker och magazines från servern
    static void fetchBooks() {
        System.out.println("Hämtar böcker...");
        try {
            String json = Unirest.get(BASE_URL + "/books")
                    .asString()
                    .getBody();
            Gson gson = new Gson();
            Type listType = new TypeToken<ArrayList<Books>>(){}.getType();
            bookList = gson.fromJson(json, listType);
            System.out.println("Klart! Hittade " + bookList.size() + " böcker");
        } catch (Exception e) {
            System.out.println("Något gick fel: " + e.getMessage());
        }
    }

    static void fetchMagazines() {
        System.out.println("Hämtar magazines...");
        try {
            String json = Unirest.get(BASE_URL + "/magazines")
                    .asString()
                    .getBody();
            Gson gson = new Gson();
            Type listType = new TypeToken<ArrayList<Magazines>>(){}.getType();
            magazineList = gson.fromJson(json, listType);
            System.out.println("Klart! Hittade " + magazineList.size() + " magazines");
        } catch (Exception e) {
            System.out.println("Något gick fel: " + e.getMessage());
        }
    }

    // Skriver ut alla böcker och tidningar i listorna

    static void printAll() {
        if (bookList.isEmpty() && magazineList.isEmpty()) {
            System.out.println("Du har inte hämtat något än! Prova val 1 eller 2 först");
            return;
        }
        System.out.println("Böcker");
        for (Books b : bookList) {
            System.out.println(b);
        }
        System.out.println("Tidninga");
        for (Magazines m : magazineList) {
            System.out.println(m);
        }
    }

    // Lägga till böcker och magazines 

    static void addBook() {
        System.out.println("Okej, fyll i info om boken:");
        System.out.print("Titel: ");
        String title = scanner.nextLine();
        System.out.print("Författare: ");
        String author = scanner.nextLine();
        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        System.out.print("Antal sidor: ");
        try {
            int pages = Integer.parseInt(scanner.nextLine());
            Books bok = new Books("0", title, true, author, genre, pages);
            bookList.add(bok);
            System.out.println("Nice, boken är tillagd!");
        } catch (NumberFormatException e) {
            System.out.println("Det där var inte ett nummer...");
        }
    }

    static void addMagazine() {
        System.out.println("Okej, fyll i info om tidningen:");
        System.out.print("Titel: ");
        String title = scanner.nextLine();
        System.out.print("Nummer: ");
        try {
            int issueNumber = Integer.parseInt(scanner.nextLine());
            System.out.print("Kategori: ");
            String category = scanner.nextLine();
            System.out.print("Utgivningsår: ");
            int year = Integer.parseInt(scanner.nextLine());
            Magazines mag = new Magazines("0", title, true, issueNumber, category, year);
            magazineList.add(mag);
            System.out.println("Nice, tidningen är tillagd!");
        } catch (NumberFormatException e) {
            System.out.println("Det där var inte ett nummer..");
        }
    }
}