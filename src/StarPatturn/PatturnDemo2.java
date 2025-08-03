package StarPatturn;

//wap Right half pyramid

/*
* 
* * 
* * * 
* * * * 
* * * * * 
* * * * * * 
 */
public class PatturnDemo2 
{
	public static void main(String[] args) {
		
		int n = 8 ;
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<=i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
