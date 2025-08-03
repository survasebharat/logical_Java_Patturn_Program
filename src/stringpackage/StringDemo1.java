package stringpackage;

public class StringDemo1 {

	public static void main(String[] args) {
		
		String str = new String("india");
		String r = str.toUpperCase();
		
		System.out.println(str);  //string object valeue are not immutable
		System.out.println(r);    //but if you assign oun anther variable to conert it is possible
	}
}
