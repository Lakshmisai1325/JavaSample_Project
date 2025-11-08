package qedge.excephandling;

public class Exception_handlingdemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	/*	try {
			int x[] = new int[5];
			x[0]=100;
			x[1]=300;
			x[2]=500;
			x[3]=600;
			x[4]=800;
			System.out.println("print length of array "+x.length);
			System.out.println("print any postion value "+x[2]);
			System.out.println("print Specific postion "+x[3]);
	
		x[3]=1000;               
		System.out.println(x[3]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		*/
		
		//divide any thing with zero
	/*	try {
			int x=2345,y=0,z;
			z=x/y;
			System.out.println(z);
		} catch (Throwable t) {
			System.out.println(t.getMessage());
			//t.printStackTrace();    //it printout all errorMessage
		}
		
		int a=8765,b=8,c;
		c=a/b;
		System.out.println(c);*/
		
		
		//suspend tool from execution
		System.out.println("I am under sleep for 5 seconds");
		Thread.sleep(5000);
		System.out.println("I am Back");
		//suspend tool from execution
		System.out.println("I am under sleep for 5 seconds");
		Thread.sleep(5000);
		System.out.println("I am Back");
		
	}
	

}
