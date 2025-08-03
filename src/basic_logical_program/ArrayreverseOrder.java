package basic_logical_program;

import java.util.Arrays;
import java.util.Collections;

public class ArrayreverseOrder {

	public static void main(String[] args) {
		//Sort and Reverse the Number
		int a[] = {90,47,42,14,9892,42,2};
		
		System.out.println("Array is ="+Arrays.toString(a));
		Arrays.sort(a);
		
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.print(a[i]+" ");
		}
		
		
	}
}
