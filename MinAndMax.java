

public class MinAndMax {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		
		int [] arr = {10,9,23,44,4};
		
		int min = arr[0];
		int max = arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min = arr[i];
			}else if(arr[i]>max) {
				max = arr[i];
			}
		}
		
		System.out.println("Minimum value is :" + min);
		System.out.println("Maximum value is :" + max);
		
		System.out.println("main method ended");

	}

}
