/*1. Find Maximum Element using ArrayList
Problem: Store integers in an ArrayList and find the maximum element.
Requirement: Do not use array. Example: Input: [3, 7, 2, 9, 5] Output: 9*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Maximum_Element {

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
		int max = Integer.MIN_VALUE;
		while (i.hasNext()) {
			Object obj = i.next();
			if ((Integer) obj > max) {
				max = (Integer) obj;
			}
		}
		if (max != Integer.MIN_VALUE) {
			System.out.println("Maximum element in List is " + max);
		} else {
			System.out.println("There is no max element in List");
		}

	}

}
