package assignment1;

import java.util.Scanner;

public class LoopingSwitchApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			char choice;
			do {
			    System.out.println("********** MENU **********");
			    System.out.println("1. Print Table of a Number");
			    System.out.println("2. Calculate Factorial");
			    System.out.println("3. Check Prime Number");
			    System.out.println("4. Print Fibonacci Series");
			    System.out.println("5. Exit");
			    System.out.println("**************************");
			    System.out.print("Enter your choice: ");
			    int option = sc.nextInt();

			    switch (option) {
			        case 1:
			            System.out.print("Enter the number: ");
			            int num = sc.nextInt();
			            for (int i = 1; i <= 10; i++) {
			                System.out.println(num + " x " + i + " = " + (num * i));
			            }
			            break;

			        case 2:
			            System.out.print("Enter the number: ");
			            int factNum = sc.nextInt();
			            int factorial = 1;
			            for (int i = 1; i <= factNum; i++) {
			                factorial *= i;
			            }
			            System.out.println("Factorial: " + factorial);
			            break;

			        case 3:
			            System.out.print("Enter the number: ");
			            int primeNum = sc.nextInt();
			            boolean isPrime = true;
			            int i = 2;
			            while (i <= primeNum / 2) {
			                if (primeNum % i == 0) {
			                    isPrime = false;
			                    break;
			                }
			                i++;
			            }
			            System.out.println(primeNum + (isPrime ? " is Prime" : " is Not Prime"));
			            break;

			        case 4:
			            System.out.print("Enter number of terms: ");
			            int terms = sc.nextInt();
			            int a = 0, b = 1;
			            System.out.print("Fibonacci: ");
			            for (int j = 1; j <= terms; j++) {
			                System.out.print(a + " ");
			                int next = a + b;
			                a = b;
			                b = next;
			            }
			            System.out.println();
			            break;

			        case 5:
			            System.out.println("Exiting...");
			            sc.close();
			            return;

			        default:
			            System.out.println("Invalid choice! Try again.");
			    }

			    System.out.print("\nBack to Menu? (Y/N): ");
			    choice = sc.next().charAt(0);

			} while (choice == 'Y' || choice == 'y');
		}
    }
}
