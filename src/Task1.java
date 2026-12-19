import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Task1{
    static class Student {
        String name;
        String surname;
        int grade;
        Student(String name, String surname, int grade) {
            this.name=name;
            this.surname=surname;
            this.grade=grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n=scanner.nextInt();
        List<Student> students=new ArrayList<>();

        for (int i=0; i<n; i++) {
            String name=scanner.next();
            String surname=scanner.next();
            int grade=scanner.nextInt();
            students.add(new Student(name, surname, grade));
        }

        for (Student s:students) {
            if (s.grade>75) {
                System.out.println(s.name + " " + s.surname + " " + s.grade);
            }
        }

        scanner.close();
    }
}