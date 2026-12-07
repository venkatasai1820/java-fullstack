

public class TwoDimensionalStringArray {

	public static void main(String[] args) {
		
		String [][] names = new String [2][3];
		
		names[0][0] = "JAVA";
		names[0][1] = "J2EE";
		names[0][2] = "HTML";
		
		names[1][0] = "REACT";
		names[1][1] = "OOPS";
		names[1][2] = "SPRING";
		
		for(int i=0;i<names.length;i++) {
			for(int j=0;j<names[i].length;j++) {
				System.out.print(names[i][j] + " | ");
			}
			System.out.println();
		}

	}

}
