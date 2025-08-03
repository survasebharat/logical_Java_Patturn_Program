package stringpackage;

public class AddTheValueofWhiteSpace {

	public static void main(String[] args) {
		
		String str = "india is my country";
		
		int count =0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==' ')
			{
				str.replace(' ', 'a');
				count++;
			}			
		}
		System.out.println("total Number of Count ="+count);
	}
}
