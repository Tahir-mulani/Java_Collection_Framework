/*11. Store and Display Student Objects
Problem: Create a Student object (id, name, marks) and store multiple objects in an ArrayList. Display all details. 
Example: Input: 3 students Output: Student1 → id=1, name=A, marks=80 Student2 → id=2, name=B, marks=75*/
package com.collection_revision_POJO_Class;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Student_APP {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();

		ArrayList list = new ArrayList();
		for (int i = 0; i < size; i++) {
			Student stud = new Student();
			System.out.println("Enter student id");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Student name");
			String name = sc.nextLine();

			System.out.println("Enter obtained marks");
			int marks = sc.nextInt();

			stud.setId(id);
			stud.setName(name);
			stud.setMarks(marks);
			list.add(stud);

		}

		Iterator itr = list.iterator();

		while (itr.hasNext()) {
			Student std = (Student) itr.next();
			System.out.println("id " + std.getId() + " name " + std.getName() + " marks" + std.getMarks());
		}

	}

}
