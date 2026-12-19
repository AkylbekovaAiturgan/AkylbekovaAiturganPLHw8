import java.util.Scanner;

public class Task8 {
    static class Fraction {
        int numerator;
        int denominator;

        Fraction(int numerator, int denominator) {
            if (denominator < 0) {
                numerator = -numerator;
                denominator = -denominator;
            }
            int g = gcd(Math.abs(numerator), Math.abs(denominator));
            this.numerator = numerator / g;
            this.denominator = denominator / g;
        }

        private static int gcd(int a, int b) {
            while (b != 0) {
                int tmp = a % b;
                a = b;
                b = tmp;
            }
            return a == 0 ? 1 : a;
        }

        Fraction add(Fraction other) {
            int num = this.numerator * other.denominator + other.numerator * this.denominator;
            int den = this.denominator * other.denominator;
            return new Fraction(num, den);
        }

        public String toString() {
            return numerator + "/" + denominator;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Fraction f1 = new Fraction(scanner.nextInt(), scanner.nextInt());
        Fraction f2 = new Fraction(scanner.nextInt(), scanner.nextInt());

        Fraction sum = f1.add(f2);
        System.out.println(sum);

        scanner.close();
    }
}