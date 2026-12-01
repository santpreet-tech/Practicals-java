
import java.util.ArrayList;

public class Poster {
    String id;
    String title;
    String category;

    ArrayList<Author> authors = new ArrayList<>();

    double finalScore;
    boolean evaluated = false;

    public Poster(String id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
    }
}
