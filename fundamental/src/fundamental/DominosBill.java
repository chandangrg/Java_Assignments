package fundamental;

public class DominosBill {

	public static void main(String[] args) {
		int numberOfPizzas = 2;
        double pricePerPizza = 399.0;
        double discountPercent = 20.0;

        // Calculate total bill
        double billAmount = numberOfPizzas * pricePerPizza;

        // Calculate discount
        double discountAmount = billAmount * discountPercent / 100;

        // Calculate final bill
        double finalBill = billAmount - discountAmount;

        System.out.println("Number of pizzas: " + numberOfPizzas);
        System.out.println("Price per pizza: " + pricePerPizza);
        System.out.println("Total Bill Amount: " + billAmount);
        System.out.println("Discount Amount (20%): " + discountAmount);
        System.out.println("Final Bill Amount: " + finalBill);
    }
}