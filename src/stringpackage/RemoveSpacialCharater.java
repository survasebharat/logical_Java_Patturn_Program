package stringpackage;

public class RemoveSpacialCharater {

	public static void main(String[] args) {
		
		String str ="HÃ©llo, My nÃ¡me is BharÃ¢t.";
		
		String st = str.replaceAll("[^a-zA-Z0-9]", " ");
		
		System.out.println(st);
		
	}
}
