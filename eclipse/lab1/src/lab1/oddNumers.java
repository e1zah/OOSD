package lab1;

import java.util.Scanner;

public class primeNumber {

    // Function to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        for (int k = 2; k <= n / 2; k++) {
            if (n % k == 0) {
                return false;
            }
        }
        return true; // very important
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number to check prime: ");
        int number = scan.nextInt();

        // Check if input number is prime
        if (isPrime(number)) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }

        // Find the largest prime less than input number
        int largestPrime = -1;
        for (int i = number - 1; i > 1; i--) {
            if (isPrime(i)) {
                largestPrime = i;
                break; // stop once we find the largest smaller prime
            }
        }

        if (largestPrime != -1) {
            System.out.println("The largest prime number less than " + number + " is " + largestPrime);
        } else {
            System.out.println("No prime number found less than " + number);
        }

        scan.close();
    

        if (largestPrime != -1) {
            System.out.println(largestPrime + " is the largest prime number less than " + number);
        } else {
            System.out.println("There is no prime number less than " + number);
        }


    }
}

