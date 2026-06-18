import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student searchStudent(int id) {
        for (Student s : students)
            if (s.getId() == id) return s;
        return null;
    }

    public void updateStudent(int id, String n, String d, double g) {
        Student s = searchStudent(id);
        if (s != null) {
            s.setName(n);
            s.setDepartment(d);
            s.setGpa(g);
        }
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
    }

    public void displayStudents() {
        for (Student s : students)
            System.out.println(s);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}