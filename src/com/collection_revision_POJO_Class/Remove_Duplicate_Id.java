/*13. Remove Duplicate Objects using Set
Problem: Store Employee objects (id, name) and remove duplicates based on id using Set or LinkedHashSet. 
Example: Input: IDs [101, 102, 101] Output: Unique IDs [101, 102]*/
package com.collection_revision_POJO_Class;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class Remove_Duplicate_Id {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter list size");
		int size = sc.nextInt();

		ArrayList list = new ArrayList();

		for (int i = 0; i < size; i++) {
			Student student = new Student();
			System.out.println("Enter Id");
			int id = sc.nextInt();

			student.setId(id);

			list.add(student);
		}

		HashSet set = new HashSet();

		Iterator itr = list.iterator();
		while (itr.hasNext()) {

			Student stud = (Student) (itr.next());
			if (!set.contains(stud.getId())) {
				set.add(stud.getId());
			}

		} 
		System.out.println("Unique ID's");
		for(Object s:set)
		{
			System.out.print((int)s+" ");
		}

	}

}
