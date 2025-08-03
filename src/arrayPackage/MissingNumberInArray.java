package arrayPackage;

public class MissingNumberInArray {

	public static void main(String[] args) {
		
		int a[]= {1,2,4,5};
		int sum1=0;
		
		for(int i=0;i<=a.length-1;i++)
		{
			sum1 = sum1+a[i];
		}
		System.out.println("total Array Of Sum1 ="+sum1);
		int sum2=0;
		
		for(int i=1;i<=5;i++)
		{
			sum2=sum2+i;
		}
		System.out.println("Total Array Of Sum2 = "+sum2);
	
		System.out.println("Missing Number ="+(sum2-sum1));
	}
}
