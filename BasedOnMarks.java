package com.codegnane.Fundamentals;
import java.util.Scanner;
   public class BasedOnMarks {
      public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the marks :");
		int marks = scanner.nextInt();
		String Grade = (marks>=100)? "O Greade":
			           (marks>=80)? "S Grade":
			           (marks>=70)? "A Grade":
			           (marks>=60)? "B Grade":
			           (marks>=50)? "C Grade":
			           (marks>=40)? "D Grade":"F Grade";
		System.out.println("Student Marks: " + marks + "Grade is : " +Grade);
		scanner.close();

	}

}
