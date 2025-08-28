package fundamental;

public class SalaryTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   double salary = 85000.0;
	        double taxPercent = 20.0;

	        // Calculate tax amount
	        double taxAmount = salary * taxPercent / 100;

	        System.out.println("Salary: " + salary);
	        System.out.println("Tax Percent: " + taxPercent + "%");
	        System.out.println("Tax Amount: " + taxAmount);
	    }
	}