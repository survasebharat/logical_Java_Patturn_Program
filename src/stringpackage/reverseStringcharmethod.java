package stringpackage;

public class reverseStringcharmethod {

	public static void main(String[] args) {
		
		String str = "bha";
		
		char []a =str.toCharArray();
		int len =a.length;
		String rev =" ";
		
		for (int i = len-1; i >=0; i--)
		{
			rev = rev+a[i];
			
		}
		System.out.println("revse String "+rev);
	}
}
