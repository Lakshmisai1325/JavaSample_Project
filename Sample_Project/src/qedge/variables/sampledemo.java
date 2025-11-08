package qedge.variables;

public class sampledemo {
	int a=50,b=80; //global variable declaration
	static int c;
public void Addition(){
	int a,b,c;   // local variable declaration
	a=10;
	b=60;
	c=a+b;
	System.out.println("Addition of numbers:"+c);
}
public void division() {
	
	c=a/b;
	//System.out.println("Division of numbers"+ c);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Addition");
	}

}
