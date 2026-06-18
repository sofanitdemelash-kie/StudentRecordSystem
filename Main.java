public class Main {
    public static void main(String[] args) {

        try {
            StudentManager manager = new StudentManager();
            FileManager.createFiles();

            manager.addStudent(new Student(1,"John","IT",3.8));
            manager.addStudent(new Student(2,"Sara","CS",3.5));
            manager.addStudent(new Student(3,"Mike","SE",3.9));

            System.out.println("All Students:");
            manager.displayStudents();

            System.out.println("\nSearch Result:");
            System.out.println(manager.searchStudent(2));

            manager.updateStudent(2,"Sara Ahmed","CS",3.7);
            manager.deleteStudent(1);

            System.out.println("\nAfter Update/Delete:");
            manager.displayStudents();

            ReportGenerator.generate(manager.getStudents());
            FileManager.saveText(manager.getStudents());
            FileManager.saveBinary(manager.getStudents());
            FileManager.saveObject(manager.getStudents());
            FileManager.readText();
            FileManager.backup();
            FileManager.fileInfo();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}