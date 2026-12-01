
import java.util.ArrayList;

public class AssignmentService {

    ArrayList<Assignment> assignments = new ArrayList<>();

    public void assign(String posterId, String evaluatorId,
                       PosterService ps,
                       ArrayList<Evaluator> evaluators) {

        if (ps.findPoster(posterId) == null) {
            System.out.println("Poster not found!");
            return;
        }

        boolean evaluatorExists = false;

        for (Evaluator e : evaluators) {
            if (e.id.equalsIgnoreCase(evaluatorId)) {
                evaluatorExists = true;
                break;
            }
        }

        if (!evaluatorExists) {
            System.out.println("Evaluator not found!");
            return;
        }

        for (Assignment a : assignments) {

            if (a.posterId.equalsIgnoreCase(posterId)
                && a.evaluatorId.equalsIgnoreCase(evaluatorId)) {

                System.out.println("Duplicate assignment!");
                return;
            }
        }

        assignments.add(new Assignment(posterId, evaluatorId));

        System.out.println("Poster assigned successfully!");
    }
}
