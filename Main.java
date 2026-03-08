import java.util.*;
public class Main {
    public static void main(String[] args) {
        HashMap<String, HashSet<String>> prereqs = new HashMap<>();
        HashMap<String, HashSet<String>> completed = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Course Enrollment Planner — Commands:");
        System.out.println("HELP");
        System.out.println("ADD_COURSE <C>");
        System.out.println("ADD_PREREQ <C> <P>");
        System.out.println("PREREQS <C>");
        System.out.println("COMPLETE <student> <C>");
        System.out.println("DONE <student>");
        System.out.println("CAN_TAKE <student> <C>");
        System.out.println("EXIT");
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String command = parts[0].toUpperCase();
            if (command.equals("HELP")) {
                System.out.println("Commands:");
                System.out.println("ADD_COURSE <C>");
                System.out.println("ADD_PREREQ <C> <P>");
                System.out.println("PREREQS <C>");
                System.out.println("COMPLETE <student> <C>");
                System.out.println("DONE <student>");
                System.out.println("CAN_TAKE <student> <C>");
                System.out.println("EXIT");
            }
            else if (command.equals("ADD_COURSE")) {
                String course = parts[1];
                prereqs.putIfAbsent(course, new HashSet<>());
                System.out.println("Added course: " + course);
            }
            else if (command.equals("ADD_PREREQ")) {
                String course = parts[1];
                String prereq = parts[2];
                if (course.equals(prereq)) {
                    System.out.println("A course cannot be its own prerequisite");
                    continue;
                }
                prereqs.putIfAbsent(course, new HashSet<>());
                prereqs.putIfAbsent(prereq, new HashSet<>());
                prereqs.get(course).add(prereq);
                System.out.println("Added prereq: " + prereq + " -> " + course);
            }
            else if (command.equals("PREREQS")) {
                String course = parts[1];
                if (!prereqs.containsKey(course)) {
                    System.out.println("Course not found");
                } else {
                    System.out.println("Prereqs for " + course + ": " + prereqs.get(course));
                }
            }
            else if (command.equals("COMPLETE")) {
                String student = parts[1];
                String course = parts[2];
                completed.putIfAbsent(student, new HashSet<>());
                completed.get(student).add(course);
                System.out.println(student + " completed " + course);
            }
            else if (command.equals("DONE")) {
                String student = parts[1];
                if (!completed.containsKey(student)) {
                    System.out.println("No record");
                } else {
                    System.out.println(student + " completed: " + completed.get(student));
                }
            }
            else if (command.equals("CAN_TAKE")) {
                String student = parts[1];
                String course = parts[2];
                HashSet<String> coursePrereqs = prereqs.get(course);
                if (coursePrereqs == null || coursePrereqs.isEmpty()) {
                    System.out.println("YES");
                    continue;
                }
                HashSet<String> studentCourses = completed.getOrDefault(student, new HashSet<>());
                boolean canTake = true;
                for (String p : coursePrereqs) {
                    if (!studentCourses.contains(p)) {
                        canTake = false;
                        break;
                    }
                }
                if (canTake) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
            else if (command.equals("EXIT")) {
                System.out.println("Goodbye!");
                break;
            }
            else {
                System.out.println("Unknown command");
            }
        }
        scanner.close();
    }
}