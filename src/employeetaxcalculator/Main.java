package employeetaxcalculator;

import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    
public static double readPositiveDouble(Scanner sc, String message) {
    double value;
    while (true) {
        System.out.print(message);
        if (sc.hasNextDouble()) {
            value = sc.nextDouble();
            if (value >= 0) {
                return value;
            } else {
                System.out.println("Value cannot be negative. Try again.");
            }
        } else {
            System.out.println("Invalid input. Enter a number.");
            sc.next();
        }
    }
}

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
ArrayList<Employee> employees = new ArrayList<>();
        do {
            System.out.println("\n=== Employee Tax Calculator ===");
            System.out.println("1. Calculate Tax for Employee");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                   double basic = readPositiveDouble(sc, "Enter Basic Salary: ");
double hra = readPositiveDouble(sc, "Enter HRA: ");
double allowances = readPositiveDouble(sc, "Enter Other Allowances: ");
double deductions = readPositiveDouble(sc, "Enter Total Deductions: ");

                    Employee emp = new Employee(name, basic, hra, allowances, deductions);
employees.add(emp);
                    double taxableIncome = emp.calculateTaxableIncome();
double tax = TaxCalculator.calculateTax(taxableIncome);

emp.printReport(tax);
                   System.out.println("Total Employees Processed: " + employees.size());
                   break;

                case 2:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 2);
    }
}