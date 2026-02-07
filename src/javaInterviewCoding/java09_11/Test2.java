package javaInterviewCoding.java09_11;

import java.util.Arrays;

public class Test2 {

	public static void main(String[] args) {
		//input array {5,4,1,2}
		//output array {8,10,40,20}
		//program using java 8 and time complexity
		int[] arr = {5,4,1,2};
		int n = arr.length;
		int[] left = new int[n];
		int[] right = new int[n];
		int[] result = new int[n];
		
		left[0] = 1;
		for(int i =1; i < n; i++) {
			left[i] = left[i-1] * arr[i-1];
		}
		right[n-1] = 1;
		for(int i = n-2; i>=0;i--) {
			right[i] = right[i + 1] * arr[i + 1];
			
		}
		for(int i =0;i< n;i++) {
			result[i] = left[i] * right[i];
		}
		System.out.println(Arrays.toString(result));
		

	}

}
