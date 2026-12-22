package cl.ufro.isoft.parking;

public class AgreementDiscount {
    private String agreement;

    public AgreementDiscount(String agreement) {
        this.agreement = agreement;
    }

    public double getDiscountPercentage() {
        if (agreement == null || agreement.isEmpty()) {
            return 0;
        }
        switch (agreement) {
            case "STUDENT":
                return 0.30;
            case "STAFF":
                return 0.50;
            default:
                throw new IllegalArgumentException("Unknown agreement: " + agreement);
        }
    }

    public double calculateFinalAmount(double purchaseAmount) {
        if (purchaseAmount < 0) {
            throw new IllegalArgumentException("Purchase amount cannot be negative");
        }
        double discountPercentage = getDiscountPercentage();
        double discountAmount = purchaseAmount * discountPercentage;
        if (purchaseAmount >= 20000) {
            discountAmount += 1000;
        }
        double finalAmount = purchaseAmount - discountAmount;
        return Math.max(finalAmount, 0);
    }
}
