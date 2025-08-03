package arrayPackage;

public class FindoutMinArray {

	public static void main(String[] args) {
		
		int c[]= {7,43,42,121,42,5};
		int min = c[0];
		
		for(int i=1;i<c.length;i++)
		{
			if(c[i]<min)
			{
				min=c[i];
			}
			
		}
		System.out.println("min no of Array ="+min);
	}
}
