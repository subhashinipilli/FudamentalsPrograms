package com.codegnane.Fundamentals;
//import java.util.Scanner;
public class NumberDivisible {

	public static void main(String[] args) {
	//Scanner scanner = new Scanner(System.in);
	int num = 15;
	String result = (num%3 == 0 && num%5 == 0)?"is divisible by 3 and 5":"is not divisible by 3 and 5";
	System.out.println(result);
	}
}
