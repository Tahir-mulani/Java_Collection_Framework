/*3. Sum of Elements in ArrayList
Problem: Calculate the sum of all elements in an ArrayList.
Example: Input: [1, 2, 3, 4] Output: 10*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Sum_Of_Elements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		int sum = 0;

		Iterator i = list.iterator();
		while (i.hasNext()) {
			Object obj = i.next();
			sum += (Integer) obj;
		}
		System.out.println("Sum of elements of the list " + sum);

	}

}
