package basic_logical_program;

import java.util.Scanner;

public class RevNumberStringBuilder {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the Number");
		int num = sc.nextInt();
		
		StringBuilder sbl = new StringBuilder();
		sbl.append(num);
		sbl.reverse();
		System.out.println(sbl);
	}
}
