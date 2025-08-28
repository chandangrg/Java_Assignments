package fundamental;

public class FixedDeposit {

	public static void main(String[] args) {
		double principal = 500000;
        double time = 5; // in years
        double rate = 6.8; // in percent

        // Calculate interest
        double interestAmount = principal * time * rate / 100;

        // Calculate final amount
        double finalAmount = principal + interestAmount;

        System.out.println("Principal Amount: " + principal);
        System.out.println("Time (Years): " + time);
        System.out.println("Rate of Interest: " + rate + "%");
        System.out.println("Interest Amount: " + interestAmount);
        System.out.println("Final Amount: " + finalAmount);
    }
}

