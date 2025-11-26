public class DiscountUtil {

    // Simple discount rule:
    // If total >= 1000 => 10% discount
    // Else => 5% discount
    public static double calculateDiscount(double totalAmount) {
        if (totalAmount >= 1000) {
            return totalAmount * 0.20;  // 20% discount
        } else {
            return totalAmount * 0.10;  // 10% discount
        }
    }
}
