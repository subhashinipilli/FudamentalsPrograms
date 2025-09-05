package com.codegnane.Fundamentals;

public class CompoundInterestMonthly {

	public static void main(String[] args) {
		 double PrincipalAmount = 12000;
	     double AmountRate = 4.5;
	     double Time = 3;
	     double n = 12;
	     double TotalAmount = PrincipalAmount * Math.pow((1 + AmountRate/(100 * n)), n * Time);
	     int T = (int)TotalAmount;
	    double compoundinterest = TotalAmount - PrincipalAmount;
	    int CI = (int)compoundinterest;
	    System.out.println("CompoundInterest : " + compoundinterest);
	    System.out.println("Total Amount : " + TotalAmount);
	    System.out.println("CompoundInterest :" + CI);
	    System.out.println("Total Amount :" + T);

	}

}
