package fundamental;
//Program to swap two numbers using a temporary variable
import java.util.Scanner;

public class SwapWithTemp {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Input two numbers
     System.out.print("Enter first number (a): ");
     int a = sc.nextInt();
     System.out.print("Enter second number (b): ");
     int b = sc.nextInt();

     System.out.println("Before Swapping: a = " + a + ", b = " + b);

     // Swapping using temp variable
     int temp = a;
     a = b;
     b = temp;

     System.out.println("After Swapping: a = " + a + ", b = " + b);
 }
}
