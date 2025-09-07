package com.codegnane.Fundamentals;
 import java.util.Scanner;
public class AreaOfRectangle {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the base: ");
         int base = scanner.nextInt();
         System.out.println("Enter the height: ");
         int height = scanner.nextInt();
         int Area = base * height;
         System.out.println("Area of a Rectangle:" + Area);
         scanner.close();
	}

}
