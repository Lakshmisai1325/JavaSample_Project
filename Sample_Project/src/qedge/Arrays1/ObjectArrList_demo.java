package qedge.Arrays1;

import java.util.ArrayList;

public class ObjectArrList_demo {

	public static void main(String[] args) {
		ArrayList<Object> cars = new ArrayList<Object>();
		cars.add("Tata Nexon");
		cars.add(34567);
		cars.add(36.678);
		cars.add('M');
		cars.add(false);
		cars.add(30);
		for (Object each : cars) {
			System.out.println(each);
		}
		
		
		
		

	}

}
