package arrayPackage;

public class ArrayDemo1 {

	public static void main(String[] args) {
		
		//15 no to chack lastnumber same of not no=15
		
		int a[] = {12,24,35,54,65,76,88,15};
		
		boolean b = lastNumber(a);
		System.out.println(b);
		
	}
	
	public static boolean lastNumber(int []num)
	{
		if(num[0]==15 ||num[num.length-1]==15)
		{
			System.out.println("Number is avalable inside The Array  "+15);
			return true;
		}
		else
		{
			System.out.println("Number is Not Avalable inside the Array");
			
			return false;
		}
	}
}
