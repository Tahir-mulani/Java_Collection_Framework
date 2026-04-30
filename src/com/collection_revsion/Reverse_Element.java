/*2. Reverse Elements in ArrayList
Problem: Reverse the elements stored in an ArrayList.
Example: Input: [1, 2, 3, 4] Output: [4, 3, 2, 1]*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.ListIterator;

public class Reverse_Element {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		ListIterator i = list.listIterator(list.size());

		while (i.hasPrevious()) {
			Object obj = i.previous();
			System.out.print(obj + " ");
		}

	}

}
