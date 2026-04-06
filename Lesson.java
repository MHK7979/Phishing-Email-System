public class Lesson {

    private int lessonId;
    private String title;
    private String topic;

    public Lesson(int lessonId, String title, String topic) {
        this.lessonId = lessonId;
        this.title = title;
        this.topic = topic;
    }

    public void startLesson() {
        System.out.println("Lesson started: " + title);
    }

    public void completeLesson() {
        System.out.println("Lesson completed: " + title);
    }
}