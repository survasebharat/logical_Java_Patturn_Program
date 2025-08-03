package stringpackage;

public class StringReverse {

	public static void main(String[] args) {
	
		String str  = "rohan";
		String rev = " ";
		
		for(int i = str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("reverse Setring ="+rev);
		
	}
}
