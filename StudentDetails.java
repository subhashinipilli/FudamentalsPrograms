package com.codegnane.Fundamentals;
import java.util.Scanner;
public class StudentDetails {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Student name: ");
		String name = scanner.nextLine();
		System.out.println("Enter the Student age: ");
		int age = scanner.nextInt();
		System.out.println("Enter the Student RollNumber: ");
		int RollNumber = scanner.nextInt();
		System.out.println("Enter the Student Grade: ");
		char Grade = scanner.next().charAt(0);
		System.out.println("Enter the Student marks: ");
		int marks = scanner.nextInt();
		System.out.println("\n-------------STUDENT DETAILS---------");
		System.out.println("Student Name: " + name);
	    System.out.println("Student Age: " + age);
	    System.out.println("Student RollNumber:" + RollNumber);
		System.out.println("Student Grade: " + Grade);
	    System.out.println("Student Marks: " +marks);
		scanner.close();
		}

}
