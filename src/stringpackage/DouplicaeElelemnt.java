package stringpackage;

public class DouplicaeElelemnt {

	public static void main(String[] args) {
		
		int arr[] = {10,20,30,40,50,60,70,70,90,100,40};
		
		boolean b = false;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println("found the Array od Elelemt"+arr[i]);
					b =true;
				}
			}
		}
		if(b ==false)
		{
			System.err.println("duplicate Element is Not Found");
		}
	}
}
