package qedge.Arrays1;

public class Object_singledim {

	public static void main(String[] args) {
		//ObjectArray we store different type data type values.
		
		/*Object x[] = {"Hello",300,56,'L',true,"chinna13"};
		for(Object each : x) {
			System.out.println(each);
		}*/
		
		Object y[][] = new Object[4][3];
		y[0][0]="EmpName";
		y[0][1]="EmpId";
		y[0][2]="Gender";
		y[1][0]="lakshmi";
		y[1][1]=1001;
		y[1][2]='F';
		y[2][0]="Chandu";
		y[2][1]=1002;
		y[2][2]='F';
		y[3][0]="Srinu";
		y[3][1]=1003;
		y[3][2]='M';
		
		System.out.println("print length of array "+y.length);
		System.out.println("print array "+y[2][2]);
		for(int i=0;i<y.length;i++) {
			for(int j=0;j<y[i].length;j++) {
				System.out.print(y[i][j]+"\t");
			}
			System.out.println();
		}
		

	}

}
