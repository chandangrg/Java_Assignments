package fundamental;

public class JioFiberCost {

	public static void main(String[] args) {
		double planCost = 699;
        double gstPercent = 18;

        double gstAmount = planCost * gstPercent / 100;
        double finalCost = planCost + gstAmount;

        System.out.println("JioFiber Silver Plan Cost: " + planCost);
        System.out.println("GST Amount (18%): " + gstAmount);
        System.out.println("Final Plan Cost: " + finalCost);
    }
}