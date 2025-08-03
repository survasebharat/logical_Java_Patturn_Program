import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
	
		
		int a[] = {9,7,11,4,41,41,43};
		int n = a.length;
		
		System.out.println("Array of Before Sorting"+Arrays.toString(a));
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp = a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("After Array Sorting ="+Arrays.toString(a));
	}
}
