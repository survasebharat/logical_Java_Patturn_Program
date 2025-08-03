package stringpackage;

import java.util.Scanner;

public class StringPalindrom {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.next();
		int len = str.length();
		String st = str;
		String rev ="";
		for (int i = len-1; i >=0; i--) {
			
			rev = rev+str.charAt(i);
		}
		if(st.equals(rev)) 
		{
			System.out.println("Number  is palinderom ");
		}
		else
		{
			System.out.println("Number is not palindrom");
		}
		
	}
}
