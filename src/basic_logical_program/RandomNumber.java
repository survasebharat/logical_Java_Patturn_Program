package basic_logical_program;

import java.util.Random;

public class RandomNumber {

	public static void main(String[] args) {
		
		Random ran = new Random();
		int i=ran.nextInt(782);
	
		System.out.println(i);
	}
}
