
import java.util.ArrayList;

public class Evaluation {
    String posterId;
    String evaluatorId;

    ArrayList<Score> scores = new ArrayList<>();

    double finalScore;

    public Evaluation(String posterId, String evaluatorId) {
        this.posterId = posterId;
        this.evaluatorId = evaluatorId;
    }
}
