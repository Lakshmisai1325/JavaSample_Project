package qedge.stringfun;

public class StringFunctions_demo {

	public static void main(String[] args) {
		/*// length
		//String str = "https://www.google.com/";
		String str1 ="lakshmi this is Testing class";
		//System.out.println(str.length());
		System.out.println(str1.length());
		
		//concat

		String X = "APJ AbdulKalam ";
		String Y = "Is a Great Scientist";
		System.out.println(X.concat(Y));
		
		//equals
		//equalsIgnoreCase
		String a = "Google";
		String b = "google";
		String c = "Google";
		String d = "Google ";
		String e = "GOOGLE";
		System.out.println(a.equals(b));//false
		System.out.println(a.equals(c));//true
		System.out.println(a.equals(d));//false
		System.out.println(a.equalsIgnoreCase(e));//true
		System.out.println(a.equalsIgnoreCase(c));*/
		
	/*	//contains()
		String A = "http://orangehrm.qedgetech.com/synfony/web/index.php/dashboard";
		String B = "dashboard";
		String C = "DASHBOARD";
		System.out.println(A.contains(B));
		System.out.println(A.contains(C));
		System.out.println(A.contains(C.toLowerCase()));
		
		//startsWith
		String ex1 ="https://google.com";
		String ex2 ="https://";
		System.out.println(ex1.startsWith(ex2));//true
		
		//endsWith
		String ex3 = ".com";
		System.out.println(ex1.endsWith(ex3));//true
		
		//charAt()
		String res = "Welcome to Selenium";
		System.out.println(res.charAt(9));
		System.out.println(res.charAt(18));
		for(int i=0;i<res.length();i++) {
			System.out.println(res.charAt(i));
		}
	*/	
		/*//how to reverse string
		String sttr = "Lakshmi Sai";
		System.out.println(sttr.length());
		for(int i=sttr.length()-1;i>=0;i--) {
			System.out.println(sttr.charAt(i));
		}*/
		
	/*	//reverse a string with Reverse function
		String exa = "ias imhskal";
		StringBuffer s = new StringBuffer(exa);
		System.out.println(s.reverse());
		
		//split()
		String dob ="04-13-2000";
		String strr[] = dob.split("-");
		System.out.println(strr[0]);
		System.out.println(strr[1]);
		System.out.println(strr[2]);
	*/
		//another example for split()
		String X ="Welcome to this very Terific World ";
		String Y[] = X.split("very");
		System.out.println(Y[0]);
		System.out.println(Y[1]);
		
		//another example
		String Stri = "INFOSYS@TCS@WIPRO@AMAZON@GOOGLE@IBM";
		String E[] = Stri.split("@");
		System.out.println(E[5]);
		for (String string : E) {
			System.out.println(string);
		}
		
		//trim()
		String rem1 = "Home       ";
		String rem2 = "       is";
		String rem3 ="   peacefull        ";
		System.out.println(rem1.trim());
		System.out.println(rem2.trim());
		System.out.println(rem3.trim());
	}

}
