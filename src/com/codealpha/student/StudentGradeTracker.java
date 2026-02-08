package com.codealpha.student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	    ArrayList<Integer> marks = new ArrayList<>();
	    String choice;

		do {

		    System.out.print("Enter number of students: ");
			int n = sc.nextInt();
		
			for (int i = 1; i <= n; i++) {
				System.out.print("Enter marks of student " + i + ": ");
				int mark = sc.nextInt();
				marks.add(mark);
			}
		
			int sum = 0;
			int highest = marks.get(0);
			int lowest = marks.get(0);
		
			for (int mark: marks) {
				 sum += mark;
				 if (mark > highest)
				     highest = mark;
				 if (mark < lowest)
				     lowest = mark;
		    }
		
		    double average = (double) sum / n;
		
		    System.out.println("\n------ Student Grade Summary ------");
			System.out.println("Total Students : " + n);
			System.out.println("Average Marks  : " + average);
			System.out.println("Highest Marks  : " + highest);
			System.out.println("Lowest Marks   : " + lowest);
			
			System.out.println("\nDo you want to continue? (yes/no): ");
			choice=sc.next();
			
		}while(choice.equalsIgnoreCase("yes"));
		
		System.out.println("\nThank you for using Student Grade Tracker!");
	
		sc.close();
     }
}
