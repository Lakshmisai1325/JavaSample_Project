package qedge.Methods;

public class Methods_demo {
static int x,y,z;           //Static Global variables
public static void addition() {    //static methods
	x=2670;
	y=7683;               //body statements
	z=x+y;
	System.out.println(z);
}
public static void division() {
	x=6775;
	y=86;
	z=x/y;
	System.out.println(z);
}
public void subtration () {    //non static methods
	x=89234;
	y=9654;
	z=x-y;
	System.out.println(z);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Methods_demo.division();
	Methods_demo.addition();
	Methods_demo ref = new Methods_demo();   //calling static methods with class name
		ref.subtration();
	}

}
