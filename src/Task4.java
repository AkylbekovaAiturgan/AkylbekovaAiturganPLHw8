import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task4 {
    static class Temperature {
        String city;
        double value;

        Temperature(String city, double value) {
            this.city = city;
            this.value = value;
        }

        double getTemperature() {
            return value;
        }

        @Override
        public String toString() {
            return city + " " + (value == (long) value ? Long.toString((long) value) : Double.toString(value));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Temperature> records = new ArrayList<>();
        double maxTemp = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < n; i++) {
            String city = scanner.next();
            double value = scanner.nextDouble();
            Temperature record = new Temperature(city, value);
            records.add(record);

            if (record.getTemperature() > maxTemp) {
                maxTemp = record.getTemperature();
            }
        }

        for (Temperature record : records) {
            if (Double.compare(record.getTemperature(), maxTemp) == 0) {
                System.out.println(record);
            }
        }

        scanner.close();
    }
}