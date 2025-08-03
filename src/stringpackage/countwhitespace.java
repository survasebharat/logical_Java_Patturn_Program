package stringpackage;

public class countwhitespace {

	public static void main(String[] args) {
		
		String str = "what is your name";
		
		int count =0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==' ')
			{
				count++;
			}
		}
		System.out.println("number of sapce in String = "+ count);
		
	}
}
