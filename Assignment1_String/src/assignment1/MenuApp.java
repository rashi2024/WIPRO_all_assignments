package assignment1;

import java.util.Scanner;

class MathOperations {
    void printTable(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    void calculateFactorial(int number) {
        int fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        System.out.println("Factorial: " + fact);
    }

    void checkPrime(int number) {
        boolean isPrime = true;
        int i = 2;
        while (i <= number / 2) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
            i++;
        }
        System.out.println(number + (isPrime ? " is Prime" : " is Not Prime"));
    }

    void printFibonacci(int terms) {
        int a = 0, b = 1;
        System.out.print("Fibonacci: ");
        for (int j = 1; j <= terms; j++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}

public class MenuApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			MathOperations math = new MathOperations();
			char ch;

			do {
			    System.out.println("********** MATH MENU **********");
			    System.out.println("1. Print Table");
			    System.out.println("2. Factorial");
			    System.out.println("3. Check Prime");
			    System.out.println("4. Fibonacci");
			    System.out.println("5. Exit");
			    System.out.println("*******************************");
			    System.out.print("Enter choice: ");
			    int choice = sc.nextInt();

			    switch (choice) {
			        case 1:
			            System.out.print("Enter number: ");
			            math.printTable(sc.nextInt());
			            break;
			        case 2:
			            System.out.print("Enter number: ");
			            math.calculateFactorial(sc.nextInt());
			            break;
			        case 3:
			            System.out.print("Enter number: ");
			            math.checkPrime(sc.nextInt());
			            break;
			        case 4:
			            System.out.print("Enter terms: ");
			            math.printFibonacci(sc.nextInt());
			            break;
			        case 5:
			            System.out.println("Exiting...");
			            sc.close();
			            return;
			        default:
			            System.out.println("Invalid choice!");
			    }

			    System.out.print("\nBack to Menu? (Y/N): ");
			    ch = sc.next().charAt(0);

			} while (ch == 'Y' || ch == 'y');
		}
    }
}
