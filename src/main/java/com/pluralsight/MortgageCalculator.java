package com.pluralsight;

import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        /*
        it would accept the principal, interest rate, and loan length
        from the user. It would display the expected monthly payment and total
        interest pai
         */
        System.out.println("Enter the principal amount you want to invest: ");
        double principal = scanner.nextDouble();
        System.out.println("Enter the interest rate as a percentage: ");
        double interestRate = (scanner.nextDouble())/100;
        System.out.println("Enter duration of investment in years");
        double years = scanner.nextDouble();
        double loanLength = years * 12;

        //Calculates total monthly payments
        double monthlyPayment = principal * ((interestRate/12) * Math.pow(1+(interestRate/12),loanLength)/(Math.pow(1+(interestRate/12),loanLength)-1));
        System.out.printf("Your total monthly payment would be: %.2f \n", monthlyPayment);

        //Get total interest over the duration
        double totalInterest = (monthlyPayment * loanLength) - principal;
        System.out.printf("Total interest is : $%.2f over %.1f years", totalInterest, years);
    }
}
