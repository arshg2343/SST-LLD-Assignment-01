import java.util.*;

public class CafeteriaSystem {
    private final Map<String, MenuItem> menu = new LinkedHashMap<>();
    private final InvoiceStore store;
    private final TaxCalculator taxCalculator;
    private final DiscountCalculator discountCalculator;
    private final InvoiceFormatter formatter;
    private int invoiceSeq = 1000;

    public CafeteriaSystem(InvoiceStore store, TaxCalculator taxCalculator,
            DiscountCalculator discountCalculator, InvoiceFormatter formatter) {
        this.store = store;
        this.taxCalculator = taxCalculator;
        this.discountCalculator = discountCalculator;
        this.formatter = formatter;
    }

    public void addToMenu(MenuItem i) {
        menu.put(i.id, i);
    }

    public void checkout(List<OrderLine> lines) {
        String invId = "INV-" + (++invoiceSeq);

        PriceCalculator pricer = new PriceCalculator(menu);
        double subtotal = pricer.subtotal(lines);

        double taxPct = taxCalculator.getTaxPercent();
        double tax = taxCalculator.calculateTax(subtotal);

        double discount = discountCalculator.calculateDiscount(subtotal, lines.size());

        double total = subtotal + tax - discount;

        String printable = formatter.format(invId, lines, pricer, subtotal, taxPct, tax, discount, total);
        System.out.print(printable);

        store.save(invId, printable);
        System.out.println("Saved invoice: " + invId + " (lines=" + store.countLines(invId) + ")");
    }
}
