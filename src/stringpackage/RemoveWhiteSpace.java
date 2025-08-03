package stringpackage;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
		
		String str ="java Programming  is  a Good Programming";
		
		System.out.println("befefore string " +str);
		
		str = str.replaceAll("\\s", "");
		System.out.println(str);
	}
}
