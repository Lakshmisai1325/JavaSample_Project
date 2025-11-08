package qedge.Arrays1;

import java.util.ArrayList;

public class Arraylist_demo {

	public static void main(String[] args) {
		// store car collection into array list class
		/*ArrayList<String> cars = new ArrayList<String>();
		cars.add("Tata Nexon");
		cars.add("Tata Tiago");
		cars.add("Tata nono");
		cars.add("Tata Safari");
		cars.add("Tata Tigor");
		cars.add("Tata Altroz");
		cars.add("Tata Indica");
		cars.add("Tata Harrier");
		System.out.println("No of elements in collection "+cars.size());
		System.out.println("print specific position value from collection :"+cars.get(3));
		for(int i=0;i<=5;i++) {
			System.out.println(cars.get(i));
		}
		//print all values from collection
		for (String each : cars) {
			System.out.println(each);
		}
		*/
		
		ArrayList<String> cars = new ArrayList<String>();
		cars.add("Tata Nexon");
		cars.add("Tata Tiago");
		cars.add("Tata nono");
		cars.add("Tata Safari");
		cars.add("Tata Tigor");
		cars.add("Tata Altroz");
		cars.add("Tata Indica");
		cars.add("Tata Harrier");
		for(int i=0;i<cars.size();i++) {
			if(i==6) {	
				//System.out.println("print values of cars: ");
				break;
			}
			System.out.println(cars.get(i));
			
		}
	}

}
