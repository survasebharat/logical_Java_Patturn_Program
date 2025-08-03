package basic_logical_program;

import java.util.Scanner;

public class reverseNumber {

	public static void main(String[] args) {
		
		 Scanner sc= new Scanner(System.in);
		 System.out.println("Enter the Number ");
		 int num = sc.nextInt();
		 
			
		 StringBuffer br = new StringBuffer(String.valueOf(num));
		 StringBuffer sff= br.reverse();
		 System.out.println("sff ="+sff);
			 
		 
	
	}
}
