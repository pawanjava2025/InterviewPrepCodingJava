package javaInterviewCoding.java8_01_10;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class java8 {

	public static void main(String[] args) {
		
		List<Integer> listofInteger = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
		List<String> listOfString = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");
		
		String inputString = "Java Concept Of The Day";
		
		int[] arr1 = new int[] {4, 2, 7, 1};
		int[] arr2 = new int[] {8, 3, 9, 5};
		
		
		
		
		//Given a list of integers, separate odd and even numbers?
		Map<Boolean, List<Integer>> oddeven = listofInteger.stream()
				.collect(Collectors.partitioningBy(i -> i % 2 == 0));
		
		Set<Entry<Boolean, List<Integer>>> entryset = oddeven.entrySet();
		
		for(Entry<Boolean,List<Integer>> entry: entryset) {
			if(entry.getKey()) {
				//System.out.println("even number");
			}else {
				//System.out.println("odd number");
			}
			List<Integer> list= entry.getValue();
			for(int i : list) {
				//System.out.println(i);
			}
			
		}
		
	//How do you remove duplicate elements from a list using Java 8 streams?
		
		
		
		List<String> uniqueElem = listOfString.stream().distinct().toList();
		
	//How do you find frequency of each character in a string using Java 8 streams?
		Map<Character,Long> countChar = inputString.chars()
				.mapToObj(ch -> (char) ch)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
	//Given a list of strings, join the strings with ‘[‘ as prefix, ‘]’ as suffix and ‘,’ as delimiter?
		
		String joinedString = listOfString.stream().collect(Collectors.joining(",", "[", "]"));
	
	//How do you merge two unsorted arrays into single sorted array using Java 8 streams?
		int[] arr3 = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).sorted().toArray();
		
		
		//S1 = String.valueOf(s1.sp)
	//How do you get three maximum numbers and three minimum numbers from the given list of integers?

		List<Integer> threeMinNum = listofInteger.stream()
				.sorted().limit(3).toList();
		List<Integer> threeMaxNum = listofInteger.stream()
				.sorted(Comparator.reverseOrder()).limit(3).toList();
		//System.out.println(threeMaxNum);
		
//Java 8 program to check if two strings are anagrams or not?
		
		String s1="RaceCar";
		String s2="CarRace";
		
		s1= Stream.of(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
		s2= Stream.of(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
		if(s1.equals(s2)) {
			//System.out.println("two string are anagrams");
		}
		
		//Find sum of all digits of a number in Java 8?
		int i= 15623;
		Integer sumOfNum= Stream.of(String.valueOf(i).split("")).collect(Collectors.summingInt(Integer::parseInt));
		
		// Find second largest number in an integer array?
		
		Integer secLargestNum= listofInteger.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		
		//Given a list of strings, sort them according to increasing order of their length?
		
		List<String> sortByLength =  listOfString.stream().sorted(Comparator.comparing(String::length)).toList();
		
		//Given an integer array, find sum and average of all elements?
		int[] array= new int[] {45, 12, 56, 15, 24, 75, 31, 89};
		
		int sum = Arrays.stream(array).sum();
		double average = Arrays.stream(array).average().getAsDouble();
		
		//How do you find common elements between two arrays?
			int[] array1=new int[] {2,3,5,1,8,9};
			int[] array2= new int[] {1,3,5,2,6,8,6,4,5,8};
			IntStream ls1= Arrays.stream(array1);
			IntStream ls2= Arrays.stream(array2);
			
			List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
	         
	        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
	        
	       // list1.stream().filter(list2::contains).forEach(System.out::println);
			
		//Reverse each word of a string using Java 8 streams?
	        String str="i love my india";
	        String revString = Arrays.stream(str.split(" ")).map(st -> new StringBuffer(st).reverse())
	        		.collect(Collectors.joining(" "));
	        
	     // reverse string 
	        int length =str.length();
	        
	        String reverseString = IntStream.range(0, length)
	        		.mapToObj( k -> str.charAt(length-1-k))
	        		.collect(Collectors.collectingAndThen(Collectors.toList(), list -> list.stream()
	        				.map(String::valueOf).collect(Collectors.joining())));
	        
	        String revStringAnotherWay = str.chars().mapToObj(ch -> (char) ch)
	        		.reduce("",(s,c) -> c + s, (s11, s22) -> s22 + s11);
	        
	        String revStrOther = str.chars().mapToObj(ch -> (char) ch)
	        		.collect(Collectors.toList())
	        		.reversed()	        		
	        		.toString();
	        //How do you find sum of first 10 natural numbers?
	        
	        int sumNum = IntStream.rangeClosed(1, 10).sum();
	        
	        //Find second largest number in an integer array?
	        
	        Integer secLargest = Arrays.stream(array1).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get(); 
			
	        //Given an integer array, find sum and average of all elements?
	        
	        int[] array3 = new int[] {4,7,2,9,1,6,8};
	        
	        int sum1 = Arrays.stream(array3).sum();
	        double average1 = Arrays.stream(array3).average().getAsDouble();
	        
	        // Reverse each word of a string using Java 8 streams
	        
	        String word = "java conceppt of the daya";
	        
	        String reverseEachWord = Arrays.stream(word.split(" "))
	        		.map(rev -> new StringBuilder(rev).reverse())
	        		.collect(Collectors.joining(" "));
	        		
		// Reverse an integer array
	        int[] array4 = new int[] {6,11,55,12,45,66,98,4,7,2,9,1,6,8,100};
	        
	        int[] reverseArray = IntStream.rangeClosed(1, array4.length)
	        		.map(i1 -> array4[array4.length -i1]).toArray();
	        
	        //Print first 10 even numbers
	      //  IntStream.rangeClosed(0, 10).map(j -> j * 2).forEach(System.out::println);
	        
	        //How do you find the most repeated element in an array?
	        Map<String,Long> elementCount = listOfString.stream()
	        		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	        Entry<String, Long> entry = elementCount.entrySet().stream().max(Map.Entry.comparingByValue()).get();
	        
	        //System.out.println("most frequent element"+entry.getKey()+"count "+entry.getValue());
	        //Palindrome program using Java 8 streams
	        
	        String inputString1 = "rotator";
	        
	        boolean ispalimdrome = IntStream.range(0, inputString1.length()/2)
	        		.noneMatch(l -> inputString1.charAt(l) != inputString1.charAt(inputString1.length()-l-1));
	        if(ispalimdrome) {
	        	//System.out.println("string is palimdrone");
	        }else {
	        	//System.out.println("String is not palimdrome");
	        }
	        //Given a list of strings, find out those strings which start with a number?
	        List<String> listOfStrings1 = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");
	        listOfStrings1.stream().filter(t -> Character.isDigit(t.charAt(0)));
	        //.forEach(System.out::println);
	        
	        //How do you extract duplicate elements from an array?
	        List<Integer> listOfIntegers1 = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);
	        Set<Integer> uniqueSet = new HashSet<Integer>();
	        
	        Set<Integer> duplicateElem1 = listOfIntegers1.stream().filter(g -> !uniqueSet.add(g)).collect(Collectors.toSet());
	        //Find first non-repeated character in a string?
	        String inputString2="java concept of the day".replaceAll("\\s+", "").toLowerCase();
	        
	        //System.out.println(inputString2);
	        
	        Map<String,Long> countChar1 = Arrays.stream(inputString2.split(""))
	        		.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
	        
	        String firstNonRepeatedChar = countChar1.entrySet().stream().filter(entry1 -> entry1.getValue() >1)
	        		.map(en -> en.getKey())
	        		.findFirst()
	        		.get();
	        
	        //generate a Fibonacci series using Java 8 Stream API
	        
	        int n=10;
	        Stream.iterate(new int[] {0,1}, f -> new int[] {f[1],f[0] + f[1]})
	        .limit(n)
	        .map(f -> f[0]);
	        //.forEach(System.out::println);
	        
	        int[] fib= {0,1};
	        IntStream.range(0, n)
	        	.map(it ->{
	        		if(it==0)return fib[0];
	        		if(it==1)return fib[1];
	        		int next = fib[0] + fib[1];
	        		fib[0] = fib[1];
	        		fib[1] = next;
	        		return next;
	        	});//.forEach("");
	        
	       // System.out.println(firstNonRepeatedChar);
	        
	    // First 10 odd numbers
	        
	        IntStream.iterate(1, ns -> ns+2)
	        .limit(10)
	        .forEach(System.out::println);
	        
		//System.out.println(Arrays.toString(reverseArray));
		
		
		

	}

}
