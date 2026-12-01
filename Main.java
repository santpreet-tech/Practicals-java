
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PosterService ps = new PosterService();
        AssignmentService as = new AssignmentService();
        EvaluationService es = new EvaluationService();
        ReportService rs = new ReportService();

        ArrayList<Evaluator> evaluators = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== RESEARCH POSTER SYSTEM =====");
            System.out.println("1. Register Poster");
            System.out.println("2. View Posters");
            System.out.println("3. Register Evaluator");
            System.out.println("4. Assign Poster");
            System.out.println("5. Evaluate Poster");
            System.out.println("6. View Rankings");
            System.out.println("7. Pending Reviews");
            System.out.println("8. Evaluator Report");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    ps.registerPoster(sc);
                    break;

                case 2:
                    ps.displayPosters();
                    break;

                case 3:

                    System.out.print("Enter Evaluator ID: ");
                    String id = sc.nextLine();

                    boolean exists = false;

                    for (Evaluator e : evaluators) {
                        if (e.id.equalsIgnoreCase(id)) {
                            exists = true;
                        }
                    }

                    if (exists) {
                        System.out.println("Evaluator ID already exists!");
                        break;
                    }

                    System.out.print("Enter Evaluator Name: ");
                    String name = sc.nextLine();

                    evaluators.add(new Evaluator(id, name));

                    System.out.println("Evaluator registered!");
                    break;

                case 4:

                    System.out.print("Enter Poster ID: ");
                    String pid = sc.nextLine();

                    System.out.print("Enter Evaluator ID: ");
                    String eid = sc.nextLine();

                    as.assign(pid, eid, ps, evaluators);
                    break;

                case 5:

                    System.out.print("Enter Poster ID: ");
                    pid = sc.nextLine();

                    System.out.print("Enter Evaluator ID: ");
                    eid = sc.nextLine();

                    es.evaluate(pid, eid, as, ps, sc);
                    break;

                case 6:
                    rs.rankings(ps);
                    break;

                case 7:
                    rs.pendingReport(as);
                    break;

                case 8:

                    System.out.print("Enter Evaluator ID: ");
                    eid = sc.nextLine();

                    rs.evaluatorReport(as, eid);
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
