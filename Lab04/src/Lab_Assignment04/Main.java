package Lab_Assignment04;

public class Main {

    public static void main(String[] args) {

        // Teacher
        String[] teacherCourses = {"Math", "Physics"};
        Teacher teacher = new Teacher("John", "Smith", "Male",
                "Science", teacherCourses);

        // Student
        Student student = new Student("Anna", "Brown", "Female",
                "S123");

        // PhdStudent
        String[] phdCourses = {"AI", "ML"};
        PhdStudent phd = new PhdStudent("David", "Lee", "Male",
                "P456", "Computer Science", phdCourses);

        // Print all
        System.out.println(teacher);
        System.out.println(student);
        System.out.println(phd);

        // Equals tests
        Teacher teacher2 = new Teacher("John", "Smith", "Male",
                "Science", new String[]{"Math", "Physics"});
        Teacher teacher3 = new Teacher("Jane", "Doe", "Female",
                "Arts", new String[]{"History"});

        System.out.println("\nteacher equals itself?         " + teacher.equals(teacher));   // true
        System.out.println("teacher equals teacher2?       " + teacher.equals(teacher2));   // true
        System.out.println("teacher equals teacher3?       " + teacher.equals(teacher3));   // false

        Student student2 = new Student("Anna", "Brown", "Female", "S123");
        Student student3 = new Student("Tom",  "Clark", "Male",   "S999");

        System.out.println("\nstudent equals student2?       " + student.equals(student2));  // true
        System.out.println("student equals student3?       " + student.equals(student3));   // false

        PhdStudent phd2 = new PhdStudent("David", "Lee", "Male",
                "P456", "Computer Science", new String[]{"AI", "ML"});
        PhdStudent phd3 = new PhdStudent("Sara", "Kim", "Female",
                "P789", "Biology", new String[]{"Genetics"});

        System.out.println("\nphd equals phd2?               " + phd.equals(phd2));          // true
        System.out.println("phd equals phd3?               " + phd.equals(phd3));           // false
    }
}
