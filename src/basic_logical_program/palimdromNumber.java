package basic_logical_program;

import java.util.Scanner;

public class palimdromNumber {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number ");
		int a = sc.nextInt();
		int b = a;
		int rev=0;
		
		while(a!=0)
		{
			rev = rev*10+rev%10;
			a = a/10;
		}
		if(b==rev)
		{
			System.out.println("Number is the Palindrom"+b);
		}
		else
		{
			System.out.println("Number is Not palindrom "+b);
		}
		
	}
}
