public class MessAddOnPricing implements AddOnPricing {
    public AddOn getAddOn() {
        return AddOn.MESS;
    }

    public double getPrice() {
        return 1000.0;
    }
}
