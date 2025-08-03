package stringpackage;

public class StringImmutsble {

	public static void main(String[] args) {
		
		//why String is Immutable
		String str = "india";  //this is the literal
		String st = new String("rohan"); //this is the StringObject
		
		str.toUpperCase();
		st.toUpperCase();
		System.out.println("String Literal ="+str);
		System.out.println("String Object ="+st);
		
	}
}
