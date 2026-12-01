public class Assignment {
    String posterId;
    String evaluatorId;
    boolean completed = false;

    public Assignment(String posterId, String evaluatorId) {
        this.posterId = posterId;
        this.evaluatorId = evaluatorId;
    }
}
