import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task9 {
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Employee> employees = new ArrayList<>();
        double sum = 0;

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            double salary = scanner.nextDouble();
            employees.add(new Employee(name, salary));
            sum += salary;
        }

        double average = n > 0 ? sum / n : 0;

        for (Employee emp : employees) {
            if (emp.salary > average) {
                System.out.println(emp.name);
            }
        }

        scanner.close();
    }
}