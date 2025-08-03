package stringpackage;

import java.util.Arrays;

public class BuiltinArrayMEthod {

	public static void main(String[] args) {
		
		//aproch 1
		int a[] = {9,4,1,35,424,55};
		
		System.out.println("Array Before Sorting"+Arrays.toString(a));
		
		Arrays.parallelSort(a);
		System.out.println("Array toString"+Arrays.toString(a));
		
		//aproch 2
		
		int arr[]= {94,492,11,342,55};
		Arrays.sort(arr);
		System.out.println("Array of Sort "+Arrays.toString(arr));
		
	}
}
