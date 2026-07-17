public class UserStory {

    private String id;
    private String title;
    private MoscowPriority priority;

    public UserStory(String id, String title, MoscowPriority priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
    }

    public void display() {
        System.out.println(id + " - " + title + " (" + priority + ")");
    }

    public MoscowPriority getPriority() {
        return priority;
    }
}