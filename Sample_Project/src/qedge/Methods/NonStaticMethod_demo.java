package qedge.Methods;

public class NonStaticMethod_demo {
int a,b,c;   //Global non static variables
public void addition() {   //Non static method
	a=567;
	b=776;
	c=a+b;
	System.out.println(c);
}
public void division() {
	a=789;
	b=56;        //body statements
	c=a/b;
	System.out.println(c);
}

	public static void main(String[] args) {
		// to call non static methods we need to create reference object for class
		NonStaticMethod_demo ref = new NonStaticMethod_demo();
		ref.addition();   
		ref.division();
	}

}
