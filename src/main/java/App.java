public class App {

    public static double calculateFare(double distance, boolean isPeakTime, int demandLevel) {

        double ratePerKm = 10.0;
        double baseFare = distance * ratePerKm;

        double surgeMultiplier = 1.0;

        if (isPeakTime) {
            surgeMultiplier += 0.5;
        }

        if (demandLevel > 50) {
            surgeMultiplier += 0.5;
        }

        return baseFare * surgeMultiplier;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Java CI/CD Application Started...");
        while (true) {
            Thread.sleep(5000);
            System.out.println("Hello from Java CI/CD Pipeline!");
        }
    }
}