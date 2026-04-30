/*10. Check Palindrome using ArrayList
Problem: Check if elements in an ArrayList form a palindrome. 
Example: Input: [1, 2, 3, 2, 1] Output: Palindrome*/
package com.collection_revsion;

import java.util.ArrayList;
import java.util.Scanner;

public class Check_Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList list = new ArrayList();
		System.out.println("Enter List size");
		int size = sc.nextInt();
		System.out.println("Enter element in List");
		for (int i = 1; i <= size; i++) {
			list.add(sc.nextInt());
		}
		
		int i = 0;
		int j = list.size()-1;
		boolean flag = true;
		while(i<j)
		{
			if(!list.get(i).equals(list.get(j)))
			{
				flag = false;
				break;
			}
			i++;
			j--;
		}
		
		if(flag)
		{
			System.out.println("List is Palindrome");
		}
		else
		{
			System.out.println("List is not Plindrome");
		}
	}

}
