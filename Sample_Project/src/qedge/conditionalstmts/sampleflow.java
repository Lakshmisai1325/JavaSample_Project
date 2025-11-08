package qedge.conditionalstmts;

import java.util.Scanner;

public class sampleflow {

	public static void main(String[] args) {
		/*Scanner s=new Scanner(System.in);
		for(int i=1;i<=5;i++) {
		System.out.println("Enter Marks:");
		int marks = s.nextInt();
		if(marks>=35) {                             //printing marks in dynamic way 
			System.out.println("pass "+marks);
		}else {
			System.out.println("fail "+marks);
		}

	}

		 */

		Scanner S = new Scanner(System.in);
		for(int i=1;i<=5;i++) {
			System.out.println("Enter your Course:");
			String course = S.next();
			switch (course) {                     //toUpperCase() it is used to convert all lower cases into upper case.
			case  "API TESTING":
				System.out.println("Course is Available "+course);
				break;
			case "SELINIUM":
				System.out.println("Course is Available "+course);
				break;
			case "TESTING":
				System.out.println("Course is Available "+course);
				break;
			case "DEVOPS":
				System.out.println("Course is NOT Available "+course);
				break;
			case "JAVA":
				System.out.println("Course is Available "+course);
				break;
			default:
				System.out.println("Course is not available " +course);
				break;
			}
		}
	}
}
