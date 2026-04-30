/*7. Remove Duplicate Elements (ArrayList Only)
Problem: Remove duplicate values from an ArrayList without using Set. 
Example: Input: [1, 2, 2, 3, 4, 4] Output: [1, 2, 3, 4]*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

public class Remove_Duplicate_Element {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}

		for (int i = 0; i < list.size(); i++) {

			for (int j = i + 1; j < list.size(); j++) {
				if (list.get(i).equals(list.get(j))) {
					list.remove(j);
					j--;
				}
			}
		}
		for (Object obj : list) {
			System.out.println(obj);
		}
	}

}
