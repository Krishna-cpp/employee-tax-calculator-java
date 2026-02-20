package employeetaxcalculator;

public class Employee {

    String name;
    double basicSalary;
    double hra;
    double otherAllowances;
    double deductions;

    public Employee(String name, double basicSalary, double hra, double otherAllowances, double deductions) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.otherAllowances = otherAllowances;
        this.deductions = deductions;
    }

    public double calculateGrossIncome() {
        return basicSalary + hra + otherAllowances;
    }

    public double calculateTaxableIncome() {
        return calculateGrossIncome() - deductions;
    }
    
    public void printReport(double tax) {

    double grossIncome = calculateGrossIncome();
    double taxableIncome = calculateTaxableIncome();
    double netIncome = grossIncome - tax;

    System.out.println("\n--- TAX REPORT ---");
    System.out.println("Employee Name: " + name);
    System.out.println("Gross Income: " + grossIncome);
    System.out.println("Taxable Income: " + taxableIncome);
    System.out.println("Tax Payable: " + tax);
    System.out.println("Net Income After Tax: " + netIncome);
}
}