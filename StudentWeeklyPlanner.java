
import java.util.Scanner;

public class StudentWeeklyPlanner {

    enum Day {
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
    }

    enum Activity {
        Programming, Practice, Studying, Revision, Rest
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Student student = new Student();

        System.out.println(" STUDENT WEEKLY PLANNER ");
        System.out.println("Student: " + student.name);

        System.out.print("Enter a day ( Monday): ");
        String day = input.nextLine();

        if (day.equalsIgnoreCase("Monday")) {
            System.out.println("Task for Monday is " + Activity.Programming);
        } else if (day.equalsIgnoreCase("Tuesday")) {
            System.out.println("Task for Tuesday is " + Activity.Practice);
        } else if (day.equalsIgnoreCase("Wednesday")) {
            System.out.println("Task for Wednesday is " + Activity.Studying);
        } else if (day.equalsIgnoreCase("Thursday")) {
            System.out.println("Task for Thursday is " + Activity.Revision);
        } else if (day.equalsIgnoreCase("Friday")) {
            System.out.println("Task for Friday is " + Activity.Programming);
        } else if (day.equalsIgnoreCase("Saturday")) {
            System.out.println("Task for Saturday is " + Activity.Rest);
        } else if (day.equalsIgnoreCase("Sunday")) {
            System.out.println("Task for Sunday is " + Activity.Studying);
        } else {
            System.out.println("Invalid day entered.");
        }

        input.close();
    }
}

class Person {
    String name = "Fatima";
}

class Student extends Person {

}