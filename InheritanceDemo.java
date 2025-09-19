import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();

        // 3 hourly workers
        workers.add(new Worker("W001", "Remy", "Mouse", "Mr", 2000, 20.00));
        workers.add(new Worker("W002", "Colette", "Tatou", "Ms", 1995, 25.00));
        workers.add(new Worker("W003", "Alfredo", "Linguini", "Mr", 1998, 18.50));

        // 3 salary workers
        workers.add(new SalaryWorker("S001", "Auguste", "Gusteau", "Chef", 1970, 0, 52000.00));
        workers.add(new SalaryWorker("S002", "Anton", "Ego", "Mr", 1965, 0, 78000.00));
        workers.add(new SalaryWorker("S003", "Django", "Mouse", "Mr", 1975, 0, 60000.00));

        double[] weeks = { 40, 50, 40 };

        for (int i = 0; i < weeks.length; i++) {
            System.out.printf("=== Week %d: %.0f hours ===%n", i + 1, weeks[i]);
            for (Worker w : workers) {
                w.displayWeeklyPay(weeks[i]);
            }
            System.out.println();
        }
    }
}
