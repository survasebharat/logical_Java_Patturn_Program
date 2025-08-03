package arrayPackage;


//Given 2 arrays of integers, a and b, return true if they have the same first element or they have the same last element. Both arrays will be length 1 or more
public class ArrayDemo2 {

	
	public static void main(String[] args) {
		
		int x[] = {45,32,21,44,54,75,76};
		int y[] = {45,69,67,87,45,87,76};
	
		boolean b = commonEnd(x,y);
		System.out.println(b);
		
	}
	
	public static boolean commonEnd(int []a,int []b)
	{
		if(a[0]==b[0]||a[a.length-1]==b[b.length-1])
		{
			System.out.println("array[0]= "+ a[0]+" array[a.length-1] "+a[a.length-1]);
			System.out.println("array[b]= "+b[0]+" array[b.length-1] "+b[b.length-1]);
			return true;
		}
		else
		{
			return false;
		}
	}
}
