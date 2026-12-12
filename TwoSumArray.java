

public class TwoSumArray {

	public static void main(String[] args) {
		
		int [] Weights = {1,2,3,4,5};
		
		int total = 0;
		
		for(int W:Weights) {
			total =+ W;	
		}
		
		int target = total/2;
		
		boolean[] dp = new boolean[target + 1];
		dp[0] = true;
		
			for(int W:Weights) {
				for(int j=target;j>=W;j--) {
					dp[j]=dp[j]||dp[j-W];
				}
			}
		
		int best = 0;
		for(int j=target;j>=0;j--) {
			if(dp[j]) {
				best = j;
				break;
			}
		}
		int difference = total -(2*best);
		System.out.println("minimum weight difference :" + difference);

	}

}
