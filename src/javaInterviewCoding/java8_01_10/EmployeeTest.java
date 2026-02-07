package javaInterviewCoding.java8_01_10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class EmployeeTest {

	public static void main(String[] args) {
		List<Employee> employeeList= new ArrayList<>();
		employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
		employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
		
		//How many male and female employees are there in the organization?
		Map<String, Long> maleFemale = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		
		//Print the name of all departments in the organization?
		List<String> nameDepart = employeeList.stream()
				.map(Employee::getDepartment)
				.distinct()
				.toList();
		
		//What is the average age of male and female employees?
		Map<String,Double> avgage = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
		
		//Get the details of highest paid employee in the organization?
		
		Optional<Employee> higestPayEmp = employeeList.stream()
				.collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		
		//Get the names of all employees who have joined after 2015?
		
		List<String> allEmpName = employeeList.stream()
				.filter(e -> e.year_joining > 2015)
				.map(Employee::getName)
				.toList();
		//Count the number of employees in each department?
		
		Map<String, Long> countDepart = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		Set<Entry<String, Long>> entryset = countDepart.entrySet();
		for(Entry<String, Long> entry:entryset) {
			//System.out.println(entry.getKey()+" ---"+entry.getValue());
		}
		
	//What is the average salary of each department?
		Map<String, Double> avarageSalDept = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
		
		Set<Entry<String,Double>> entryset1 = avarageSalDept.entrySet();
		for(Entry<String,Double> entry: entryset1) {
		//	System.out.println(entry.getKey()+"---avaerage salary --"+entry.getValue());
			
		}
				
	//Get the details of youngest male employee in the product development department?
		
		Optional<Employee> youngestEmployeeByDept = employeeList.stream()
				.filter(e -> e.getGender()=="Male" && e.getDepartment()=="Product Development")
				.min(Comparator.comparingInt(Employee::getAge));
	//Who has the most working experience in the organization?
		Optional<Employee> expEmployee = employeeList.stream()
				.sorted(Comparator.comparingInt(Employee::getYear_joining)).findFirst();
				
		// How many male and female employees are there in the sales and marketing team?
		
		Map<String, Long> malefemaleBydept = employeeList.stream()
				.filter(e -> e.getDepartment() == "Sales And Marketing")
				.collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		
		//What is the average salary of male and female employees?
		
		Map<String, Double> avgSalMaleFem = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
		
		//List down the names of all employees in each department?
		Map<String, List<Employee>> allEmpEachDept = 
				employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));
		Set<Entry<String,List<Employee>>> entrySet = allEmpEachDept.entrySet();
		
		for(Entry<String, List<Employee>> entry : entrySet) {
			//System.out.println(entry.getKey());
			//System.out.println("------------------------------------------");
			List<Employee> listOfEmployees = entry.getValue();
			for(Employee e: listOfEmployees) {
				//System.out.println(e.getName());
				
			}
			
		}
				//.entrySet().forEach(System.out::println);;
		//What is the average salary and total salary of the whole organization?
		
		DoubleSummaryStatistics avgSalAndtotal = employeeList.stream()
				.collect(Collectors.summarizingDouble(Employee::getSalary));
		
		//Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
		
		Map<Boolean,List<Employee>> partioningEmployeeByAge = employeeList.stream()
				.collect(Collectors.partitioningBy(e -> e.getAge() > 25));
		Set<Entry<Boolean, List<Employee>>> entryset3 = partioningEmployeeByAge.entrySet();
		for(Entry<Boolean, List<Employee>> entry: entryset3) {
			System.out.println("----------------------------");
			if(entry.getKey()) {
				//System.out.println("employee age is greater than 25");
			}else {
				//System.out.println("employee age is less than 25");
			}
			System.out.println("----------------------------");
			List<Employee> list1 = entry.getValue();
			for(Employee e: list1) {
				//System.out.println(e.getName());
			}
		}
		
		Optional<Employee> oldestEmployee = employeeList.stream().max(Comparator.comparingInt(Employee::getAge));
		Employee em=oldestEmployee.get();
		System.out.println(em.getName()+"--"+em.getDepartment());
		
		//System.out.println(avgSalAndtotal.getSum());
		

	}

}
