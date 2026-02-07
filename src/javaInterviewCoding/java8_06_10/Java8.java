package javaInterviewCoding.java8_06_10;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8 {

	public static void main(String[] args) {
		int[] ar1 = {1, 2, 3, 4, 5};
        int[] ar2 = {2, 3, 4, 6, 7};
        
      //output ={2,3,4} common element //output ={1,5,6,7} distinct element using java 8
        
        List<Integer> list1 = IntStream.of(ar1).boxed().collect(Collectors.toList());
        List<Integer> list2 = IntStream.of(ar2).boxed().collect(Collectors.toList());
        
        List<Integer> commonElement = list1.stream().filter(list2::contains)
        		.collect(Collectors.toList());
        
        List<Integer> distinctElement = Stream.concat(list1.stream(), list2.stream())
        		.filter(e -> !(list1.contains(e) && (list2.contains(e))))
        		.collect(Collectors.toList());
        
        //Given a list of integers, find out all the even numbers that exist in the list using Stream functions?
        List<Integer> list3 = Arrays.asList(10,15,8,49,25,98,32,98,10,15);
        //list3.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
        
        ///* When numbers are given as Array int[] arr = {10,15,8,49,25,98,32}; */
        
        int[] arr3 = {10,15,8,49,25,98,32};
        
        Map<Boolean, List<Integer>> evennum = Arrays.stream(arr3).boxed()
        		.collect(Collectors.partitioningBy(num -> num % 2 == 0));
        
        //Given a list of integers, find out all the numbers starting with 1 using Stream functions?
        
        List<String> startWith1 = list3.stream().map(s -> s + "")
        		.filter(st -> st.startsWith("1"))
        		.collect(Collectors.toList());
        //How to find duplicate elements in a given integers list in java using Stream functions?
        
        Set<Integer> set = new HashSet<>();
        list3.stream().filter(n -> !set.add(n));
      //  .forEach(System.out::println);
        
        //Given a list of integers, find the maximum value element present in it using Stream functions?
        
        int maxValue = list3.stream().max(Integer::compare).get();
        
        //Given a String, find the first non-repeated character in it using Stream functions?
        
        String input = "Java articles are Awesome";
        Character NonRepchar = input.chars()
        		.mapToObj(cha -> Character.toLowerCase(Character.valueOf((char) cha)))
        		.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
        		.entrySet().stream()
        		.filter(entry -> entry.getValue() ==1)
        		.map(entry -> entry.getKey())
        		.findFirst()
        		.get();
        
        System.out.println(NonRepchar);
        
        //System.out.println(distinctElement);

	}

}
