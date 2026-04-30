/*12. Find Topper using ArrayList
Problem: From a list of Student objects, find the student with highest marks. 
Example: Input: marks = [70, 85, 90] Output: Student with 90 marks*/
package com.collection_revision_POJO_Class;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Student_Highest_Marks {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter list size");
		int size = sc.nextInt();

		ArrayList list = new ArrayList();

		for (int i = 0; i < size; i++) {
			Student student = new Student();
			System.out.println("enter student " + (i + 1) + " marks");
			int marks = sc.nextInt();

			student.setMarks(marks);
			list.add(student);

		}

		Iterator itr = list.iterator();
		int max = Integer.MIN_VALUE;
		while (itr.hasNext()) {
			Student stud = (Student) (itr.next());
			if (stud.getMarks() > max) {
				max = stud.getMarks();
			}
		}
		System.out.println("Student with Highest Marks " + max);

	}

}
