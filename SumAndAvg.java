

public class SumAndAvg {

	public static void main(String[] args) {

		int[] marks = { 99, 98, 97, 96, 95, 94 };

		double sum = 0;
		double avg = 0;

		// for each loop
		// for(int m:marks) {
		// sum = sum + m;
		// }
		avg = sum / marks.length;

		for (int i = 0; i < marks.length; i++) {
			sum = sum + marks[i];
		}
		avg = sum / marks.length;

		System.out.println("Sum of total marks :" + sum);
		System.out.println("Avg of marks :" + avg);

	}

}
