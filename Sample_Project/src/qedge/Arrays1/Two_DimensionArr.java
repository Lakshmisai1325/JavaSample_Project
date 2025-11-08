package qedge.Arrays1;

public class Two_DimensionArr {

	public static void main(String[] args) {
		// store login data into array
	/*	String str[][] = new String[4][2];//4 rows and 2 columns
		str[0][0]="Admin1";
		str[0][1]="Test2";
		str[1][0]="Admin2";
		str[1][1]="Test3";
		str[2][0]="Admin3";
		str[2][1]="Test4";
		str[3][0]="Admin4";
		str[3][1]="Test5";
		System.out.println("Print length of rows "+str.length);
		System.out.println("print cell length in " +str[0].length);//to specify column length we should use rows number str[0]
		System.out.println("print specific row cell data "+str[2][1]);
		//iterate all rows and column
		for(int i=0;i<str.length;i++) {
			for(int j=0;j<str[i].length;j++) {
				System.out.print(str[i][j]+"\t");// here "\t" is used to create tab space b/w them two column
			}
			System.out.println();
		}*/
		
		
		
		// store login data into two-dimnension with second syntax
		String login[][] = {{"Admin1","Test2"},{"Admin2","Test3"},{"Admin3","Test4"},{"Admin4","Test5"}};
		System.out.println("Print lenth of rows "+login.length);
		for(int i=0;i<login.length;i++) {
			for(int j=0;j<login[i].length;j++) {
				System.out.print(login[i][j] +"\t");
			}
			System.out.println();
		}
		
		
		
		
		
		
	}

}
