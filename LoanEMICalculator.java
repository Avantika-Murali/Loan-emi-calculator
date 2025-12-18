import java.sql.*;
import java.util.Scanner;

public class LoanEMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter loan amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter duration (in years): ");
        int years = sc.nextInt();

        // EMI calculation
        double monthlyRate = annualRate / (12 * 100);
        int n = years * 12;
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, n)) / 
                     (Math.pow(1 + monthlyRate, n) - 1);

        System.out.printf("Monthly EMI is: %.2f\n", emi);

        // MySQL connection
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to my
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/LoanDB", "root", "1234567890"); 

            // Prepare insert query
            String query = "INSERT INTO LoanDetails (name, loan_amount, interest_rate, duration_years, emi) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setDouble(2, principal);
            pst.setDouble(3, annualRate);
            pst.setInt(4, years);
            pst.setDouble(5, emi);

            // Execute insert
            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Loan details saved to database.");
            }

            // Close connections
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
