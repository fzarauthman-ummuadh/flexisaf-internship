public class StudentPlanner {
    enum Day {
        Monday, Tusday, Wednesday, Thursday, Friday, Saturday, Sunday
    }

    enum Activity {
        Study, Practice, Programming, Rest
    }

    public static void main(String[] args) {
        Student student = new Student();
        Day day = Day.Monday;
        Activity activity = Activity.Programming;
        System.out.println(student.name);
        System.out.println(day);
        System.out.println(activity);
    }
}

class Person {
    String name = "Fatima";
}

class Student extends Person {
}