import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    public static void createFiles() throws Exception {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdir();
    }

    public static void saveText(ArrayList<Student> students) throws Exception {
        PrintWriter pw = new PrintWriter("data/students.txt");
        for (Student s : students) pw.println(s);
        pw.close();
    }

    public static void readText() throws Exception {
        Scanner sc = new Scanner(new File("data/students.txt"));
        while (sc.hasNextLine()) System.out.println(sc.nextLine());
        sc.close();
    }

    public static void saveBinary(ArrayList<Student> students) throws Exception {
        DataOutputStream dos =
                new DataOutputStream(new FileOutputStream("data/students.dat"));

        dos.writeInt(students.size());

        for (Student s : students) {
            dos.writeInt(s.getId());
            dos.writeUTF(s.getName());
            dos.writeUTF(s.getDepartment());
            dos.writeDouble(s.getGpa());
        }
        dos.close();
    }

    public static void saveObject(ArrayList<Student> students) throws Exception {
        ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("data/students.ser"));
        oos.writeObject(students);
        oos.close();
    }

    public static void backup() throws Exception {
        File f = new File("data/students.ser");
        if (!f.exists()) return;

        BufferedInputStream bis =
                new BufferedInputStream(new FileInputStream(f));
        BufferedOutputStream bos =
                new BufferedOutputStream(new FileOutputStream("data/backup.ser"));

        int x;
        while ((x = bis.read()) != -1) bos.write(x);

        bis.close();
        bos.close();
    }

    public static void fileInfo() {
        File f = new File("data/students.txt");

        System.out.println("Name: " + f.getName());
        System.out.println("Path: " + f.getAbsolutePath());
        System.out.println("Size: " + f.length());
        System.out.println("Modified: " + f.lastModified());
    }
}