import java.util.Scanner;

public class Task3 {
    static class Rectangle {
        double width;
        double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        double area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            Rectangle rect = new Rectangle(scanner.nextDouble(), scanner.nextDouble());
            System.out.println((long) rect.area());
        }

        scanner.close();
    }
}