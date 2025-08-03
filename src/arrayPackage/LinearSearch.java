package arrayPackage;

public class LinearSearch {

	public static void main(String[] args) {
		
		int arr[]= {10,20,30,40,50,60};
		int b = 50;
		
		boolean flag = false;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==b)
			{
				System.out.println("Number is Found"+arr[i]);
				flag = true;
				break;
			}
		}
		if(flag == false)
		{
			System.out.println("Number is Not Found");
		}
	}
}
