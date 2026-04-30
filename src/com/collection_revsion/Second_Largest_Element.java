/*6. Find Second Largest Element
Problem: Find the second largest element in an ArrayList. 
Example: Input: [10, 20, 4, 45, 99] Output: 45*/
package com.collection_revsion;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;

public class Second_Largest_Element {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		Iterator itr = list.iterator();
		int max = Integer.MIN_VALUE;
		int smax = Integer.MIN_VALUE;

		while (itr.hasNext()) {

			int val = (Integer) itr.next();
			if (val > max) {
				smax = max;
				max = val;
			} else if (val > smax && val != max) {
				smax = val;
			} else {
			}
		}
		if (smax != Integer.MIN_VALUE) {
			System.out.println("Second largest element in List " + smax);
		} else {
			System.out.println("there is no Second Largest Element in List");
		}

	}

}
