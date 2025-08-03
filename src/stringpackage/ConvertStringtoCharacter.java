package stringpackage;
//wap to Conver the String into Character
public class ConvertStringtoCharacter {

	public static void main(String[] args) {
		
		String str = "java technology";
		
		char ch[] = str.toCharArray();
		
		for(char c :ch)
		{
			System.out.print(c+ " ");
		}
	}
}
