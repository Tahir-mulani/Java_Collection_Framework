/*8. Merge Two ArrayLists
Problem: Combine two ArrayLists into a single ArrayList. Example: 
Input: [1, 2] and [3, 4] Output: [1, 2, 3, 4]*/
package com.collection_revsion;
import java.util.ArrayList;
import java.util.Scanner;
public class Merge_Two_List {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list1 = new ArrayList();
		ArrayList list2 = new ArrayList();
		System.out.println("enter first list size");
		int n1 = sc.nextInt();
		System.out.println("enter second list size");
		int n2 = sc.nextInt();
		
		System.out.println("enter first list element");
		for(int i=1;i<= n1;i++)
		{
			list1.add(sc.nextInt());
		}
		System.out.println("enter second list element");
		for(int i=1;i<= n2;i++)
		{
			list2.add(sc.nextInt());
		}
		
	
		
		
	}

}
