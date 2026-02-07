package javaInterviewCoding.java09_11;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] ={2,3,4,9,9,9};
		int b[]={2,3,7};
		int c[]= {2,3,1};
		
		//print common element using stream
		//and lamda expression
		
		List<Integer> common = Arrays.stream(a)
				.boxed()
				.filter(x -> Arrays.stream(b).anyMatch(y -> y==x))
				.filter(x -> Arrays.stream(c).anyMatch(z -> z==x))
				.distinct()
				.collect(Collectors.toList());
		System.out.println(common);
		
		Addition addition = (a1,b1) -> a1 + b1;
		int result = addition.add(10, 20);
		System.out.println(result);
		

	} 

}

interface Addition{
int add (int a, int b );
} 
