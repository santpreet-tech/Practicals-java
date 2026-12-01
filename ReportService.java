
import java.util.ArrayList;

public class ReportService {

    public void rankings(PosterService ps) {

        ArrayList<Poster> list = new ArrayList<>();

        for (Poster p : ps.posters) {
            if (p.evaluated) {
                list.add(p);
            }
        }

        list.sort((a, b) ->
            Double.compare(b.finalScore, a.finalScore)
        );

        System.out.println("\n===== POSTER RANKINGS =====");

        int rank = 1;

        for (Poster p : list) {

            System.out.println(
                rank + ". " + p.title +
                " | " + p.id +
                " | Score: " + p.finalScore
            );

            rank++;
        }

        if (list.isEmpty()) {
            System.out.println("No evaluated posters yet.");
        }
    }

    public void pendingReport(AssignmentService as) {

        System.out.println("\n===== PENDING REVIEWS =====");

        int count = 0;

        for (Assignment a : as.assignments) {

            if (!a.completed) {

                System.out.println(
                    "Poster: " + a.posterId +
                    " | Evaluator: " + a.evaluatorId
                );

                count++;
            }
        }

        System.out.println("Total Pending: " + count);
    }

    public void evaluatorReport(AssignmentService as, String id) {

        int total = 0;
        int completed = 0;

        for (Assignment a : as.assignments) {

            if (a.evaluatorId.equalsIgnoreCase(id)) {

                total++;

                if (a.completed) {
                    completed++;
                }
            }
        }

        System.out.println("Evaluator: " + id);
        System.out.println("Total Assignments: " + total);
        System.out.println("Completed: " + completed);
        System.out.println("Pending: " + (total - completed));
    }
}
