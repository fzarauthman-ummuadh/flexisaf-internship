public class NestedClassDemo {
    private String school = "Nile University";

    protected void displaySchool() {
        System.out.println("School: " + school);
    }

    static class Student {

        public void showStudent() {
            System.out.println("I am a student.");
        }
    }

    class Course {

        public void showCourse() {
            System.out.println("Course: Information Systems");
            System.out.println("School: " + school);
        }
    }

    interface Greeting {
        void sayHello();
    }

    public static void main(String[] args) {
        NestedClassDemo demo = new NestedClassDemo();
        demo.displaySchool();
        Student student = new Student();
        student.showStudent();
        Course course = demo.new Course();
        course.showCourse();
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from the Anonymous Class!");
            }
        };

        greet.sayHello();
    }
}