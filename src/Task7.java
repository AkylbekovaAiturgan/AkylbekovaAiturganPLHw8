import java.util.Scanner;

public class Task7 {
    static class Student {
        String name;
        int mathScore;
        int physicsScore;
        int chemistryScore;

        Student(String name, int mathScore, int physicsScore, int chemistryScore) {
            this.name = name;
            this.mathScore = mathScore;
            this.physicsScore = physicsScore;
            this.chemistryScore = chemistryScore;
        }

        double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        boolean hasPassed() {
            return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            int math = scanner.nextInt();
            int physics = scanner.nextInt();
            int chemistry = scanner.nextInt();

            Student student = new Student(name, math, physics, chemistry);
            if (student.hasPassed()) {
                System.out.println(student.name + " " + student.average());
            }
        }

        scanner.close();
    }
}