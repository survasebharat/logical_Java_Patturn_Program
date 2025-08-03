package arrayPackage;

public class SumOfArray {

	public static void main(String[] args) {
		
		int [] a = {8,9,20,28,84,27,40,40};
		int sum=0;
		
		for(int i:a)
		{
			sum = sum+i;
		}
		System.out.println("array of Sum ="+sum);
	}
}
