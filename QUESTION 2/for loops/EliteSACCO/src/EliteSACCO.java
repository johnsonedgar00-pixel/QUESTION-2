import java.util.Scanner;

public class EliteSACCO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double INTEREST_RATE = 0.05; // 5% interest rate
        
        System.out.println("=== ELITE SACCO INVESTMENT CALCULATOR ===");
        System.out.print("Enter number of teachers: ");
        int numberOfTeachers = scanner.nextInt();
        
        // For loop implementation
        for (int i = 1; i <= numberOfTeachers; i++) {
            System.out.println("\n--- Teacher " + i + " ---");
            System.out.print("Enter principal amount: ");
            double principal = scanner.nextDouble();
            
            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();
            
            // Calculate investment value: A = P(1 + r)^t
            double investmentValue = principal * Math.pow(1 + INTEREST_RATE, time);
            
            System.out.printf("Initial Investment: UGX %.2f%n", principal);
            System.out.printf("Investment after %d years: UGX %.2f%n", time, investmentValue);
            System.out.printf("Interest Earned: UGX %.2f%n", (investmentValue - principal));
        }
        
        scanner.close();
        System.out.println("\nThank you for using Elite SACCO Calculator!");
    }
}