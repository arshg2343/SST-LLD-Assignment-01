public class StudentTaxCalculator implements TaxCalculator {
    public double getTaxPercent() {
        return 5.0;
    }

    public double calculateTax(double subtotal) {
        return subtotal * (getTaxPercent() / 100.0);
    }
}
