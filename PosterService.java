
import java.util.ArrayList;
import java.util.Scanner;

public class PosterService {

    ArrayList<Poster> posters = new ArrayList<>();

    public void registerPoster(Scanner sc) {

        System.out.print("Enter Poster ID: ");
        String id = sc.nextLine();

        if (findPoster(id) != null) {
            System.out.println("Poster ID already exists!");
            return;
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        Poster p = new Poster(id, title, category);

        System.out.print("Enter number of authors: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {

            System.out.print("Author Name: ");
            String name = sc.nextLine();

            System.out.print("Author Email: ");
            String email = sc.nextLine();

            p.authors.add(new Author(name, email));
        }

        posters.add(p);

        System.out.println("Poster registered successfully!");
    }

    public Poster findPoster(String id) {

        for (Poster p : posters) {
            if (p.id.equalsIgnoreCase(id)) {
                return p;
            }
        }

        return null;
    }

    public void displayPosters() {

        for (Poster p : posters) {
            System.out.println(
                p.id + " | " + p.title + " | " + p.category
            );
        }

        if (posters.isEmpty()) {
            System.out.println("No posters registered.");
        }
    }
}
