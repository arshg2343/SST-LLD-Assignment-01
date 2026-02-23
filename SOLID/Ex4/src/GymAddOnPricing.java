public class GymAddOnPricing implements AddOnPricing {
    public AddOn getAddOn() {
        return AddOn.GYM;
    }

    public double getPrice() {
        return 300.0;
    }
}
