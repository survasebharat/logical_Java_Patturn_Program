package stringpackage;

public class StringDemo9 {

	public static void main(String[] args) {
		
		String s1  = "Hyderbad is a Nice City";
		
		String []words =  s1.split(" "); //space is Dilimiter
		
		for(String word : words)
		{
			System.out.println(word);
		}
	}
}
