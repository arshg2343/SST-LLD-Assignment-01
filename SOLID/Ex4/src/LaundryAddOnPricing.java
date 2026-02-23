public class LaundryAddOnPricing implements AddOnPricing {
    public AddOn getAddOn() {
        return AddOn.LAUNDRY;
    }

    public double getPrice() {
        return 500.0;
    }
}
