package stringpackage;

public class CountNoOfDigits {

	public static void main(String[] args) {
		
		
		int num = 398493;
		 int sum = 0;
		 while(num >0)
		 {
			 sum = sum+num%10;
			 num = num/10;
		 }
		 System.out.println("Sum of Digits ="+sum );
		
		
	}
}
