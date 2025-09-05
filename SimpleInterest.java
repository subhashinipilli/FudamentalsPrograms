package com.codegnane.Fundamentals;
import java.util.Scanner;
public class SimpleInterest {
   public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the PrincipalAmount:");
		double PrincipalAmount = scanner.nextDouble();
		System.out.println("Enter the AmountRate:");
		double AmountRate = scanner.nextDouble();
		System.out.println("Enter the Time:");
		double Time = scanner.nextDouble();
		double simpleinterest = PrincipalAmount*AmountRate*Time/100;
		int SI = (int)simpleinterest;
		double TotalAmount = PrincipalAmount + simpleinterest;
		int T = (int)TotalAmount;
		System.out.println("SimpleInterest : " + simpleinterest);
		System.out.println("Total Amount : " + TotalAmount);
		System.out.println("SimpleInterest : " + SI);
		System.out.println("Total Amount : " + T);
		scanner.close();

	}

}
