package stringpackage;

import java.util.Scanner;

public class CountNumberOFDigite {

	public static void main(String[] args) {
		
		int no = 90230;
		int count =0;
		while(no>0)
		{
			no = no/10;
			count++;
		}
		System.out.println("counted number ="+count);
		
	}
}
