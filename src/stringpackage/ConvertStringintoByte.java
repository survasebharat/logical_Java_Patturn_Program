package stringpackage;

//wap Convert String into Byte
public class ConvertStringintoByte {

	public static void main(String[] args) {
		
		String str = "ABCDEF";
		
		byte b[]  = str.getBytes();
		
		for(byte te :b)
		{
			System.out.print(te+" ");
		}
	}
}
