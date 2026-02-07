package ps;

import java.util.HashMap;
import java.util.Map;

public class Test {
	
	public static int minSubArrayLen(int target,int[] nums) {
		int left =0;
		int sum=0;
		int minLen=Integer.MAX_VALUE;
		for(int right=0; right< nums.length;right++) {
			sum +=nums[right];
			while(sum >=target) {
				minLen=Math.min(minLen, right-left+1);
				sum -= nums[left];
				left++;
			}
		}
		return minLen==Integer.MAX_VALUE?0:minLen;
	}

	public static void main(String[] args) {
		
		int[] nums= {2,3,1,2,4,3};
		int target=7;
		System.out.println(minSubArrayLen(target,nums));

	//1.write a java program to count the occurrences of
		// each character in string
		
	
	}

}
