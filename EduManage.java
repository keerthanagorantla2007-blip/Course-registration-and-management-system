import java.util.*;

class EduManage {

    static Scanner sc = new Scanner(System.in);

    static String savedUser = "";
    static String savedPass = "";

    static ArrayList<String> courses = new ArrayList<>();
    static ArrayList<String> enrolled = new ArrayList<>();

    public static void main(String[] args) {

        courses.add("Mathematics");
        courses.add("Physics");
        courses.add("Computer Science");
        courses.add("Data Structures");
        courses.add("Web Development");

        int choice;

        do {
            System.out.println("\n===== EduManage System =====");
            System.out.println("1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    signup();
                    break;

                case 2:
                    if (login()) {
                        dashboard();
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);
    }

    static void signup() {

        System.out.print("Create Username: ");
        savedUser = sc.nextLine();

        System.out.print("Create Password: ");
        savedPass = sc.nextLine();

        System.out.println("Account Created Successfully!");
    }

    static boolean login() {

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals(savedUser) && pass.equals(savedPass)) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            return false;
        }
    }

    static void dashboard() {

        int choice;

        do {
            System.out.println("\n===== Dashboard =====");
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll Course");
            System.out.println("3. View Enrolled Courses");
            System.out.println("4. Remove Course");
            System.out.println("5. Course Schedule");
            System.out.println("6. Exam Performance");
            System.out.println("7. Faculty Remarks");
            System.out.println("8. Logout");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayCourses();
                    break;

                case 2:
                    enrollCourse();
                    break;

                case 3:
                    displayEnrolled();
                    break;

                case 4:
                    removeCourse();
                    break;

                case 5:
                    showSchedule();
                    break;

                case 6:
                    showPerformance();
                    break;

                case 7:
                    showRemarks();
                    break;

                case 8:
                    System.out.println("Logged out.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);
    }

    static void displayCourses() {

        System.out.println("\nAvailable Courses:");

        for (String c : courses) {
            System.out.println(c);
        }
    }

    static void enrollCourse() {

        System.out.print("Enter course name: ");
        String course = sc.nextLine();

        if (courses.contains(course)) {

            if (!enrolled.contains(course)) {
                enrolled.add(course);
                System.out.println("Course Enrolled Successfully!");
            } else {
                System.out.println("Already Enrolled.");
            }

        } else {
            System.out.println("Course Not Found.");
        }
    }

    static void displayEnrolled() {

        System.out.println("\nEnrolled Courses:");

        if (enrolled.isEmpty()) {
            System.out.println("No Courses Enrolled.");
        } else {

            for (String c : enrolled) {
                System.out.println(c);
            }
        }
    }

    static void removeCourse() {

        System.out.print("Enter course to remove: ");
        String course = sc.nextLine();

        if (enrolled.remove(course)) {
            System.out.println("Course Removed Successfully.");
        } else {
            System.out.println("Course Not Found.");
        }
    }

    static void showSchedule() {

        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};
        String[] times = {"9AM", "11AM", "2PM", "4PM"};

        Random r = new Random();

        System.out.println("\nCourse Schedule:");

        for (String c : enrolled) {

            String day = days[r.nextInt(days.length)];
            String time = times[r.nextInt(times.length)];

            System.out.println(c + " -> " + day + " " + time);
        }
    }

    static void showPerformance() {

        Random r = new Random();

        System.out.println("\nExam Performance:");

        for (String c : enrolled) {

            int marks = r.nextInt(41) + 60;

            String grade;

            if (marks >= 90)
                grade = "A+";
            else if (marks >= 80)
                grade = "A";
            else if (marks >= 70)
                grade = "B";
            else
                grade = "C";

            System.out.println(c + " -> Marks: " + marks + " Grade: " + grade);
        }
    }

    static void showRemarks() {

        Random r = new Random();

        System.out.println("\nFaculty Remarks:");

        for (String c : enrolled) {

            int marks = r.nextInt(41) + 60;

            String remark;

            if (marks >= 85)
                remark = "Excellent Performance";
            else if (marks >= 70)
                remark = "Good Progress";
            else
                remark = "Needs Improvement";

            System.out.println(c + " -> " + remark);
        }
    }
}
