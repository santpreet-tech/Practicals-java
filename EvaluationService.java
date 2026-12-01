
import java.util.ArrayList;
import java.util.Scanner;

public class EvaluationService {

    ArrayList<Evaluation> evaluations = new ArrayList<>();

    ArrayList<EvaluationCriteria> criteria = new ArrayList<>();

    public EvaluationService() {

        criteria.add(new EvaluationCriteria("Research Quality", 10, 40));
        criteria.add(new EvaluationCriteria("Presentation", 10, 30));
        criteria.add(new EvaluationCriteria("Innovation", 10, 30));
    }

    public void evaluate(String posterId, String evaluatorId,
                         AssignmentService as,
                         PosterService ps,
                         Scanner sc) {

        Assignment selected = null;

        for (Assignment a : as.assignments) {

            if (a.posterId.equalsIgnoreCase(posterId)
                && a.evaluatorId.equalsIgnoreCase(evaluatorId)) {

                selected = a;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Assignment not found!");
            return;
        }

        if (selected.completed) {
            System.out.println("Already evaluated!");
            return;
        }

        Evaluation ev = new Evaluation(posterId, evaluatorId);

        double total = 0;

        for (EvaluationCriteria c : criteria) {

            double marks;

            while (true) {

                System.out.print(c.name + " (Max " + c.maxMarks + "): ");

                marks = Double.parseDouble(sc.nextLine());

                Score score = new Score(c, marks);

                if (score.validateScore()) {
                    ev.scores.add(score);
                    break;
                }

                System.out.println("Invalid marks! Try again.");
            }

            total += (marks / c.maxMarks) * c.weight;
        }

        ev.finalScore = total;

        evaluations.add(ev);

        selected.completed = true;

        Poster p = ps.findPoster(posterId);

        p.finalScore = total;
        p.evaluated = true;

        System.out.println("Evaluation completed!");
        System.out.println("Final Score: " + total + "/100");
    }
}
