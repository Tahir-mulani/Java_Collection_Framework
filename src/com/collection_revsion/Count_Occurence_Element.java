/*5. Count Occurrence of Element
Problem: Count how many times a specific number appears in an ArrayList.
Example: Input: [1, 2, 2, 3, 2], target = 2 Output: 3*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Count_Occurence_Element {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		System.out.println("Enter target Element");
		int target = sc.nextInt();

		Iterator itr = list.iterator();
		int count = 0;
		while (itr.hasNext()) {
			Object obj = itr.next();
			if ((Integer) obj == target) {
				count++;
			}

		}
		System.out.println(count);

	}

}
