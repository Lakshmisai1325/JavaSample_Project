package qedge.Arrays;

public class singleArray {

	public static void main(String[] args) {
		// store integer values into array collection
		/*int x[] = new int[5];
		x[0]=100;
		x[1]=300;
		x[2]=500;
		x[3]=600;
		x[4]=800;
		System.out.println("print length of array "+x.length);
		System.out.println("print any postion value "+x[2]);
		System.out.println("print Specific postion "+x[3]);*/
		
		/*for (int i : x) {
			System.out.println(i);
		}*/
		/*x[3]=1000;                //updation of specific value to index
		System.out.println(x[3]);*/
		
		
		//store string type data into array collection
		String str[]= {"Mon","Tue","Wes","Thus","Fri","Sat","Sun"};
		System.out.println("print length of the array "+str.length);
		System.out.println("print specific postion "+str[4]);
		//print each position value from array
		for(String each:str) {
			System.out.println(each);
		}
		System.out.println("=====================================");
		for(int i=0;i<=3;i++) {       //by using for loop printing data in array (we use str.length also)
 			System.out.println(str[i]);	//by using i it will print in integer type but by using str[i] it printing string type.
		}
		
		
		
		
		
		
		
		
		
		
	}

}
