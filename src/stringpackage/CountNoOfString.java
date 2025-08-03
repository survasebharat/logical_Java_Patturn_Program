package stringpackage;

import java.util.Arrays;
import java.util.Scanner;

public class CountNoOfString {

	public static void main(String[] args) {
		
	
		String str = " hello bharat How are you";
		String[] split = str.trim().split("\\s+");
		System.out.println(Arrays.toString(split));
		System.out.println(split.length);



	}
}
