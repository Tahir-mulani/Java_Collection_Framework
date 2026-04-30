/*9. Find Missing Number
Problem: Given numbers from 1 to N in an ArrayList with one missing, find the missing number. 
Example: Input: [1, 2, 4, 5] Output: 3*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Scanner;

public class Missing_Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 0; i < size; i++) {
			list.add(sc.nextInt());
		}
		
		int max = Integer.MIN_VALUE;
		for(int i=0;i<list.size();i++)
		{
			int val = (int)list.get(i);
			if(val > max)
			{
				max = val;
			}
		}

		for(int i=1;i<= max;i++) {
			if(!list.contains(i))
			{
				System.out.print(i+" ");
			}
		}
	}

}
