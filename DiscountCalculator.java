package com.codegnane.Fundamentals;
import java.util.Scanner;
public class DiscountCalculator {
 public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   System.out.println("Enter the PurchaseAmount : ");
   double PurchaseAmount = scanner.nextDouble();
   double discount = (PurchaseAmount >= 100)?0.2:(PurchaseAmount >=50)?0.1:0.0;
   double discountAmount = PurchaseAmount * discount;
   double remainingAmount = PurchaseAmount - discount;
   double PercentageDiscount = discount * 100;
   System.out.println("Amount after applying" + PercentageDiscount + "%discount:" +remainingAmount);
   System.out.println("Discount Applied : " + discountAmount);
   scanner.close();
	}

}
