package com.codegnane.Fundamentals;
import java.util.Scanner;
public class AreaOfCricle {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the radius: ");
		int radius = scanner.nextInt();
		double pi = 3.14;
		double Area = pi*radius*radius;
		System.out.println("Area of acCricle: " + Area);
		scanner.close();

	}

}
