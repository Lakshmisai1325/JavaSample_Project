package qedge.Methods;

public class sample {
	public static void addition(int x, int y) {  //Arguments
		int z=x+y;
		System.out.println(z);		
	}
	public static String verify_Strings(String str1,String str2) {
		String res ="";
		if(str1.equalsIgnoreCase(str2)) {
			res="Strings are Equals";
		}else {
			res="Strings are not Equals";
		}
		return res;
	}
	public static boolean compare_value(int a ,int b) {
		if(a==b) {
			return true;
		}else {
			return false;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sample.addition(68, 34);

		boolean x = sample.compare_value(67, 67);  //
		System.out.println(x);

		String result = sample.verify_Strings("HEllo", "World");
		System.out.println(result);
	}

}
