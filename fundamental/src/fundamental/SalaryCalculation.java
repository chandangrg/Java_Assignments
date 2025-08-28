package fundamental;

public class SalaryCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 double basicSalary = 85000.0;

	        // Allowances
	        double taPercent = 15.0;
	        double daPercent = 20.0;
	        double hraPercent = 18.0;

	        // Deductions
	        double pfPercent = 20.0;
	        double taxPercent = 25.0;

	        // Calculate allowances
	        double taAmount = basicSalary * taPercent / 100;
	        double daAmount = basicSalary * daPercent / 100;
	        double hraAmount = basicSalary * hraPercent / 100;

	        // Gross salary
	        double grossAmount = basicSalary + taAmount + daAmount + hraAmount;

	        // Calculate deductions
	        double pfAmount = basicSalary * pfPercent / 100;
	        double taxAmount = basicSalary * taxPercent / 100;

	        // Net salary
	        double netAmount = grossAmount - (pfAmount + taxAmount);

	        // Display results
	        System.out.println("Basic Salary: " + basicSalary);
	        System.out.println("TA Amount (15%): " + taAmount);
	        System.out.println("DA Amount (20%): " + daAmount);
	        System.out.println("HRA Amount (18%): " + hraAmount);
	        System.out.println("Gross Salary: " + grossAmount);
	        System.out.println("PF Deduction (20%): " + pfAmount);
	        System.out.println("Tax Deduction (25%): " + taxAmount);
	        System.out.println("Net Salary: " + netAmount);
	    }
	}