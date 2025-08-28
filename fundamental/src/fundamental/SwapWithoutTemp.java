package fundamental;

import java.util.Scanner;

public class SwapWithoutTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.println("Before Swapping: a = " + a + ", b = " + b);

        // Swapping without temp
        a = a + b;  // Step 1
        b = a - b;  // Step 2
        a = a - b;  // Step 3

        System.out.println("After Swapping: a = " + a + ", b = " + b);
    }
}