package cracckify;

public class DynamicProgrammingElevenNovTwentySix {

	public static void main(String[] args) {
		int[] nums= {2,7,9,3,1};
		/*
		 * You are a professional robber planning to rob houses along a street. Each
		 * house has a certain amount of money stashed, the only constraint stopping you
		 * from robbing each of them is that adjacent houses have security systems
		 * connected and it will automatically contact the police if two adjacent houses
		 * were broken into on the same night. Given an integer array nums representing
		 * the amount of money of each house, return the maximum amount of money you can
		 * rob tonight without alerting the police.
		 */
		System.out.println(rob(nums));

	}

	private static int rob(int[] nums) {
		int n = nums.length;
		int[] robbed = new int[n];
		
		if(n==1) return nums[0];
		
		robbed[0]=nums[0];
		robbed[1]= Math.max(nums[0],nums[1]);
		
		for(int i=2;i<n;i++) {
			robbed[i]= Math.max(robbed[i-1], robbed[i-2]+nums[i]);
		}
		return robbed[n-1];
	}

}
