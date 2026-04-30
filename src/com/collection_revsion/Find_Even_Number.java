/*4. Find Even Numbers in ArrayList
Problem: Extract all even numbers from an ArrayList into another list.
Example: Input: [1, 2, 3, 4, 5] Output: [2, 4]*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Find_Even_Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		Iterator i = list.iterator();
		while (i.hasNext()) {
			Object obj = i.next();
			if ((Integer) obj % 2 == 0) {
				System.out.println((Integer) obj);
			}
		}

	}

}
