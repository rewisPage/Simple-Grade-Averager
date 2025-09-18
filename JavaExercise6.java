package prototype;

import java.util.Scanner;

// Grade Averager

/*
 * Write a program that:
 * Prompts the user to input grades for 5 students, each with 3 subjects (store in a 2D array).
 * Calculates and displays the average grade for each student.
 */
public class JavaExercise6 
{

	public static void main(String[] args) 
	{
	
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Grade Averager".toUpperCase());
		
		System.out.print("Enter the number of Students: ");
		int numStudents = scanner.nextInt();
		
		System.out.print("Enter the number of Subjects: ");
		int numSubjects = scanner.nextInt();
		
		String subjectName[] = new String [numSubjects];
		double grades[][] = new double [numStudents][numSubjects];
		double totalSum[] = new double [numStudents];
		double gradeAverage[] = new double [numStudents];
		
		System.out.println("\nEnter the Subject Name:");
		
		scanner.nextLine();
		for (int i = 0; i < numSubjects; i++)
		{
			System.out.print("Subject " + (i+1) + ": ");
			subjectName[i] = scanner.nextLine();
		}
		
		for (int i = 0; i < numStudents; i++)
		{
			System.out.println("\nEnter the Grade for Student " + (i+1) + ":");
			
			for (int j = 0; j < numSubjects; j++)
			{
				System.out.print(subjectName[j] + " Grade: ");
				grades[i][j] = scanner.nextDouble();
				
				totalSum[i] += grades[i][j];
			}
		}
		
		for (int i = 0; i < numStudents; i++)
		{
			gradeAverage[i] = totalSum[i] / numSubjects;
		}
		
		System.out.println("\nGRADE RESULT:");
		for (int i = 0; i < numStudents; i++)
		{
			System.out.printf("Grade Average of Student " + (i+1) + ": %.2f", gradeAverage[i]);
			System.out.println();
		}
		
		
		scanner.close();
		
		
		
		
	}
}
