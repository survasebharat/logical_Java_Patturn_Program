package stringbuilder_package;
//inser the String Based oun Index Posion
public class StringBuilderDemo2 {

	public static void main(String[] args) {
		
		StringBuffer sb = new StringBuffer("Hello");  //mutable Class
		sb.insert(1, "java");
		System.out.println(sb);
		
	}
}
