package javaInterviewCoding.java8_06_10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EmployeeTest {

	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<>();
		empList.add(new Employee(1, "Yanksha", 28, 123, "F", "HR", "Blore", 2020));
		empList.add(new Employee(2, "Francesca", 29, 120, "F", "HR", "Hyderabad", 2015));
		empList.add(new Employee(3, "Ramesh", 30, 115, "M", "HR", "Chennai", 2014));
		empList.add(new Employee(4, "Melanie", 32, 125, "F", "HR", "Chennai", 2013));

		empList.add(new Employee(5, "Padma", 22, 150, "F", "IT", "Noida", 2013));
		empList.add(new Employee(6, "Milad", 27, 140, "M", "IT", "Gurugram", 2017));
		empList.add(new Employee(7, "Uzma", 26, 130, "F", "IT", "Pune", 2016));
		empList.add(new Employee(8, "Ali", 23, 145, "M", "IT", "Trivandam", 2015));
		empList.add(new Employee(9, "Ram", 25, 160, "M", "IT", "Blore", 2010));
		
		//Group the Employees by city.
		Map<String,List<Employee>> groupByCity= empList.stream()
				.collect(Collectors.groupingBy(Employee::getCity));
		
		//Find the count of male and female employees present in the organization.
		
		Map<String, Long> genderCount = empList.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		
		//Find the count of male and female present in each department
		Map<String, Map<String, Long>> genderCountByDept = empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptName,
						Collectors.groupingBy(Employee::getGender,Collectors.counting())));
		
		//.Find the count of male and female present in each department
		Map<String,Map<String,Long>> countGenderByDept = empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptName,Collectors.groupingBy(Employee::getGender,Collectors.counting())));
		//Print the names of all distinct departments in the organization.
		List<String> distDepartment = empList.stream().map(Employee::getDeptName).distinct().toList();
		
		//Print employee details whose age is greater than 28 in the organisation.
		//empList.stream().filter(emp -> emp.getAge() > 28 ).forEach(System.out::println);
		
		//Find maximum age/oldest of employee in the organisation.
		
		Optional<Employee> oldestAge = empList.stream().max(Comparator.comparingInt(Employee::getAge));
		
		//Print Average age of Male and Female Employees in the organisation.

		Map<String,Double> avgAgeMaleFemale = empList.stream()
				.collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingDouble(Employee::getAge)));
				
		
		System.out.println(avgAgeMaleFemale);
		

	}

}
