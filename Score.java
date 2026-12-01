
public class Score {
    EvaluationCriteria criteria;
    double marks;

    public Score(EvaluationCriteria criteria, double marks) {
        this.criteria = criteria;
        this.marks = marks;
    }

    public boolean validateScore() {
        return marks >= 0 && marks <= criteria.maxMarks;
    }
}
