public interface TaxCalculator {
    double getTaxPercent();

    double calculateTax(double subtotal);
}
