public class Demo {

    public static void main(String[] args) {

        UserStory us1 = new UserStory(
                "US-001",
                "Student Login",
                MoscowPriority.MUST_HAVE);

        UserStory us2 = new UserStory(
                "US-002",
                "Register Course",
                MoscowPriority.MUST_HAVE);

        UserStory us3 = new UserStory(
                "US-003",
                "View Courses",
                MoscowPriority.SHOULD_HAVE);

        UserStory us4 = new UserStory(
                "US-004",
                "Drop Course",
                MoscowPriority.COULD_HAVE);

        UserStory us5 = new UserStory(
                "US-005",
                "Registration Confirmation",
                MoscowPriority.WONT_HAVE);

        System.out.println("Prioritised Backlog");

        us1.display();
        us2.display();
        us3.display();
        us4.display();
        us5.display();

        System.out.println("\nAcceptance Checks");

        System.out.println("US-001: " + StoryPolicy.check(us1));
        System.out.println("US-002: " + StoryPolicy.check(us2));
        System.out.println("US-003: " + StoryPolicy.check(us3));
        System.out.println("US-004: " + StoryPolicy.check(us4));
        System.out.println("US-005: " + StoryPolicy.check(us5));
    }
}