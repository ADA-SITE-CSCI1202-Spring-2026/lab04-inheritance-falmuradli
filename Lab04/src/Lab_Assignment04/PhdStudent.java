// PhdStudent.java
package Lab_Assignment04;
import java.util.Arrays;                                      // ✅ was missing

public class PhdStudent extends Student {
    private String department;
    private String[] courses;

    public PhdStudent(String firstName, String lastName, String gender,
                      String studentId, String department, String[] courses) {
        super(firstName, lastName, gender, studentId);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String[] getCourses() { return courses; }
    public void setCourses(String[] courses) { this.courses = courses; }

    @Override
    public String toString() {
        return "PhdStudent { " + super.toString() +
                ", department='" + department + '\'' +
                ", courses=" + Arrays.toString(courses) + " }";
    }

    public boolean equals(PhdStudent pStud) {
        return super.equals(pStud) &&
                this.department.equals(pStud.department) &&   // ✅ was pStud (object!)
                Arrays.equals(this.courses, pStud.courses);
    }
}
