package com.codegnane.Fundamentals;

public class DiscountAmount {

	public static void main(String[] args) {
		double bill = 12000;
		double FillAmount = (bill > 1000)?bill-(bill*0.10):bill;
		System.out.println(FillAmount);
	}

}
