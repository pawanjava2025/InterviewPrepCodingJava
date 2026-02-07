package javaInterviewCoding.java09_11;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8 {

	public static void main(String[] args) {
		
		int[] arr3 = {10,15,8,49,25,98,32};
		Map<Boolean,List<Integer>> evenNum = Arrays.stream(arr3).boxed()
				.collect(Collectors.partitioningBy(n -> n%2==0));
		System.out.println(evenNum);
		

	}

}
