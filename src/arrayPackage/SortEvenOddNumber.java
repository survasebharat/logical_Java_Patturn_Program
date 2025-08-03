package arrayPackage;

public class SortEvenOddNumber {

	public static void main(String[] args) {
		
		int a[] = {8,9,10,29,30,405,83};
		
		System.out.println("Even Number is ");
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
			{
				System.out.print(" "+a[i]);
			}
			
		}
		
		System.out.println();
		System.out.println("Odd Number is =");
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]%2!=0)
			{
				System.out.print(" "+a[i]);
			}
		}
		
	}
}
