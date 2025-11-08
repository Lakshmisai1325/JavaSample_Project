package qedge.looping;

public class demo2 {

	public static void main(String[] args) {
		// print name for 10 times
		/*for(int i=1;i<=10;i++) {
			System.out.println("Lakshmi"+" "+i);
		}
		//print name for 5 times
		for(int i=1;i<=10;i+=2) {
			System.out.println("sai"+ i);
		}
		//print name for 10 times
		for(int i=10;i>=1;i--) {
			System.out.println("chinna"+ i);
		}
		//print name for 5 times
		for(int i=10;i>=1;i-=2) {
			System.out.println("chandu"+i);
		}
		*/
		
		
		/*int num = 16;
		System.out.println("Mulitiplication Table of"+num +":");      //Multiplication of tables
		 
		for(int i=1;i<=20;i++) {
			int x = num*i;
			System.out.println(num + "*" + i + "=" + x);
			
		}*/
		
		/*int i=0;
		while(i<=20) {
			System.out.println("Print 0 to 20 even numbers"+i);   //while loop
			i+=2;
		}*/
		
		/*int i=1;
		while(i<=20){
			System.out.println(i);           // odd number printing by using while loop
			i+=2;
		}
		*/
		
		/*int i=1;
		do {
			System.out.println(i);         // printing odd number by using do while loop
			i+=2;
		} while(i<=20);
		*/	
	
		int i=1;
		while (!(i%2==0)) {
			System.out.println(i);
			i+=1;
		}
	}

}
