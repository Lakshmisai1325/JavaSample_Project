package qedge.operators;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*int x=200;
		x++;
		System.out.println(x);
		int y=460;
		y+=30;                         // Auto increment and auto decrement operators.
		System.out.println(y);
		int a=390;
		a--;
		System.out.println(a);
		int b=679;
		a-=68;
		System.out.println(b);
		*/
		
		/*int x=200,y=300,z=200;
		System.out.println("Comparing X and Z values"+" "+(x==z));
		System.out.println("Comparing X and Y values"+" "+(x==y));
		System.out.println("Comparing x and y values"+" "+(x!=y));  // relational operators
		System.out.println("comparing x and z values"+" "+(x!=z));
		System.out.println("greater than"+" "+(y>x));
		System.out.println(x>y);
		System.out.println(x<y);
		System.out.println(x>=y);
		System.out.println(x<=z);
		*/
		
		int x=300,y=500,z=300;
		System.out.println(x==z && y!=z);//true
		System.out.println(x==z && y==z);//false
		System.out.println(x==y || x==z);//true          // logical operators
		System.out.println(x!=z || x==z);//true
		System.out.println(x!=z || y<z);//false
		System.out.println(!(x!=z));//true
		System.out.println(!(x==z));//false
	}

}
