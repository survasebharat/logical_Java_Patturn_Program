package StarPatturn;

import java.util.Scanner;

//wap Invert Heaf pyramid

/*
 * * * * * * * * 
* * * * * * * 
* * * * * * 
* * * * * 
* * * * 
* * * 
* * 
* 

 
 
 */
public class InvertRightPuramid 
{
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("enter  pyramid Number ");
		int n=sc.nextInt();
		
		for(int i=n;i>0;i--)
		{
			for(int j=0;j<i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	
	}

}
