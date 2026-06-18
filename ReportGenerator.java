import java.util.ArrayList;

public class ReportGenerator {

    public static void generate(ArrayList<Student> students) {

        if (students.isEmpty()) return;

        double high = students.get(0).getGpa();
        double low = students.get(0).getGpa();
        double sum = 0;

        for (Student s : students) {
            if (s.getGpa() > high) high = s.getGpa();
            if (s.getGpa() < low) low = s.getGpa();
            sum += s.getGpa();
        }

        System.out.println("Total Students: " + students.size());
        System.out.println("Highest GPA: " + high);
        System.out.println("Lowest GPA: " + low);
        System.out.println("Average GPA: " + (sum / students.size()));
    }
}