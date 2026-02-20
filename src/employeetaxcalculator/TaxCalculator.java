package employeetaxcalculator;

public class TaxCalculator {

    public static double calculateTax(double taxableIncome) {

        double tax = 0;

        if (taxableIncome <= 300000) {
            tax = 0;
        }
        else if (taxableIncome <= 600000) {
            tax = (taxableIncome - 300000) * 0.05;
        }
        else if (taxableIncome <= 900000) {
            tax = (300000 * 0.05) + (taxableIncome - 600000) * 0.10;
        }
        else if (taxableIncome <= 1200000) {
            tax = (300000 * 0.05) +
                  (300000 * 0.10) +
                  (taxableIncome - 900000) * 0.15;
        }
        else if (taxableIncome <= 1500000) {
            tax = (300000 * 0.05) +
                  (300000 * 0.10) +
                  (300000 * 0.15) +
                  (taxableIncome - 1200000) * 0.20;
        }
        else {
            tax = (300000 * 0.05) +
                  (300000 * 0.10) +
                  (300000 * 0.15) +
                  (300000 * 0.20) +
                  (taxableIncome - 1500000) * 0.30;
        }

        return tax;
    }
}