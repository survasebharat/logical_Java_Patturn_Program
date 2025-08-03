package stringpackage;

//how to reverse the Particular String 
public class StringDemo10
{
		public static void main(String[] args) {
			
			
			String str = "my name is  bharat";  //target bharat print return
			
			String [] st =str.split(" ");
			
			for(String s :st)
			{
				if(s.equals("bharat"))
				{
					
					StringBuffer fr = new StringBuffer(s);
					fr.reverse();
					System.out.println(fr);
					
				}
				else
				{
					System.out.print(s+" ");
				}
				
				
			}
			
			
		}
}
