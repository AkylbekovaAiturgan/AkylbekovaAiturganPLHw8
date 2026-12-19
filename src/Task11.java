import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task11 {
    static class Date implements Comparable<Date> {
        int day;
        int month;
        int year;

        private static final String[] MONTH_NAMES = {
                "", "January", "February", "March", "April", "May", "June",
                "July",  "August", "September", "October", "November", "December"
        };

        private static final int[] DAYS_IN_MONTH = {
                0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
        };

        Date() {
            this(1, 1, 2000);
        }

        Date(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        private static boolean isLeapYear(int y) {
            return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        }

        boolean isValidDate() {
            if (year < 1 || month < 1 || month > 12) {
                return false;
            }
            int maxDay = DAYS_IN_MONTH[month];
            if (month == 2 && isLeapYear(year)) {
                maxDay = 29;
            }
            return day >= 1 && day <= maxDay;
        }

        boolean updateDate(int d, int m, int y) {
            Date candidate = new Date(d, m, y);
            if (!candidate.isValidDate()) {
                return false;
            }
            this.day = d;
            this.month = m;
            this.year = y;
            return true;
        }

        String getDayOfWeek() {
            if (!isValidDate()) {
                return "Invalid Date";
            }
            int y = year;
            int m = month;
            if (m < 3) {
                m += 12;
                y -= 1;
            }
            int k = y % 100;
            int j = y / 100;
            int h = (day + (13 * (m + 1)) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;
            String[] days = {
                    "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"
            };
            return days[h];
        }

        private long toDays() {
            long y = year;
            long m = month;
            if (m <= 2) {
                y -= 1;
                m += 12;
            }
            long leapDays = y / 4 - y / 100 + y / 400;
            long monthDays = (153 * (m - 3) + 2) / 5;
            return 365 * y + leapDays + monthDays + day - 1;
        }

        long calculateDifference(Date otherDate) {
            return Math.abs(this.toDays() - otherDate.toDays());
        }

        void printDate() {
            if (!isValidDate()) {
                System.out.println("Invalid Date: " + day + "/" + month + "/" + year);
                return;
            }
            System.out.println(MONTH_NAMES[month] + " " + day + ", " + year);
        }

        public int compareTo(Date other) {
            if (this.year != other.year) {
                return Integer.compare(this.year, other.year);
            }
            if (this.month != other.month) {
                return Integer.compare(this.month, other.month);
            }
            return Integer.compare(this.day, other.day);
        }
    }

    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date invalid = new Date(29, 2, 2023);

        System.out.print("d1: ");
        d1.printDate();
        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("d1 day of week: " + d1.getDayOfWeek());

        System.out.print("invalid: ");
        invalid.printDate();
        System.out.println("invalid valid: " + invalid.isValidDate());

        if (!d1.updateDate(31, 4, 2023)) {
            System.out.println("Error: failed to update d1 to April 31, 2023.");
        }
        if (d1.updateDate(29, 2, 2024)) {
            System.out.print("Updated d1: ");
            d1.printDate();
            System.out.println("Updated d1 day of week: " + d1.getDayOfWeek());
        }

        Date d2 = new Date(19, 12, 2026);
        System.out.println("Difference between d1 and d2 (days): " + d1.calculateDifference(d2));

        List<Date> dates = new ArrayList<>();
        dates.add(new Date(19, 12, 2026));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(29, 2, 2024));
        dates.add(new Date(15, 6, 2023));

        Collections.sort(dates);
        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}