class Course {
    static String platformName = "LearnOnline";
    private final String courseTitle;
    private final int duration;

    public Course(String courseTitle, int duration) {
        this.courseTitle = courseTitle;
        this.duration = duration;
    }

    public static void displayPlatform() {
        System.out.println("Platform: " + platformName);
    }

    public void displayCourse() {
        System.out.println("Course Title: " + courseTitle + ", Duration: " + duration + " weeks");
    }
}
