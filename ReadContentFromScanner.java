

import java.util.Scanner;

public class ReadContentFromScanner {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size : ");
		int Size = sc.nextInt();
		
		int [] arr = new int[Size];
		System.out.println("Enter the Elements : ");
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();	
		}
		System.out.println("Even Numbers From Arrays");
		for(int a:arr) {
			if(a%2==0) {
				System.out.println(a +" ");
			}
		}

	}

}
