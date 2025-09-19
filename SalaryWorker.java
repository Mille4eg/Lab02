public class SalaryWorker extends Worker {
    private final double annualSalary;

    public SalaryWorker(String id, String firstName, String lastName, String title, int yob, double hourlyPayRate,
            double annualSalary) {
        super(id, firstName, lastName, title, yob, hourlyPayRate);
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52.0;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weeklyPay = calculateWeeklyPay(hoursWorked);

        System.out.printf("Salary Worker: %s %s%n", getFirstName(), getLastName());
        System.out.printf("  Annual Salary: $%.2f%n", annualSalary);
        System.out.printf("  Weekly Pay (annual/52): $%.2f%n%n", weeklyPay);
    }

    @Override
    public String toCSV() {
        return String.format("%s,%s,%s,%s,%d,%.2f,%.2f",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), getHourlyPayRate(), annualSalary);
    }

    @Override
    public String toXML() {
        return String.format(
                "<SalaryWorker><ID>%s</ID><FirstName>%s</FirstName><LastName>%s</LastName><Title>%s</Title><YOB>%d</YOB><HourlyPayRate>%.2f</HourlyPayRate><AnnualSalary>%.2f</AnnualSalary></SalaryWorker>",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), getHourlyPayRate(), annualSalary);
    }

    @Override
    public String toJSON() {
        return String.format(
                "{ \"ID\":\"%s\", \"FirstName\":\"%s\", \"LastName\":\"%s\", \"Title\":\"%s\", \"YOB\":%d, \"HourlyPayRate\":%.2f, \"AnnualSalary\":%.2f }",
                getID(), getFirstName(), getLastName(), getTitle(), getYOB(), getHourlyPayRate(), annualSalary);
    }
}
