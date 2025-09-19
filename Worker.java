public class Worker extends Person {
    private final double hourlyPayRate;

    public Worker(String id, String firstName, String lastName, String title, int yob, double hourlyPayRate) {
        super(id, firstName, lastName, title, yob);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate() {
        return hourlyPayRate;
    }

    public double calculateWeeklyPay(double hoursWorked) {
        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);

        double regularPay = regularHours * hourlyPayRate;
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;

        return regularPay + overtimePay;
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);

        double regularPay = regularHours * hourlyPayRate;
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;
        double totalPay = regularPay + overtimePay;

        System.out.printf("Worker: %s %s%n", getFirstName(), getLastName());
        System.out.printf("  Regular Hours: %.2f, Pay: $%.2f%n", regularHours, regularPay);
        System.out.printf("  Overtime Hours: %.2f, Pay: $%.2f%n", overtimeHours, overtimePay);
        System.out.printf("  Total Weekly Pay: $%.2f%n%n", totalPay);
    }

    public String toCSV() {
        return String.format("%s,%s,%s,%s,%d,%.2f",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), hourlyPayRate);
    }

    public String toXML() {
        return String.format(
                "<Worker><ID>%s</ID><FirstName>%s</FirstName><LastName>%s</LastName><Title>%s</Title><YOB>%d</YOB><HourlyPayRate>%.2f</HourlyPayRate></Worker>",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), hourlyPayRate);
    }

    public String toJSON() {
        return String.format(
                "{ \"ID\":\"%s\", \"FirstName\":\"%s\", \"LastName\":\"%s\", \"Title\":\"%s\", \"YOB\":%d, \"HourlyPayRate\":%.2f }",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), hourlyPayRate);
    }
}
