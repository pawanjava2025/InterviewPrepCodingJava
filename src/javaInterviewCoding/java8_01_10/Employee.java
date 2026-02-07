package javaInterviewCoding.java8_01_10;

public class Employee {
	int id;
	String name;
	int age;
	String gender;
	String department;
	int year_joining;
	double salary;
	public Employee(int id, String name, int age, String gender, String department, int year_joining, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.department = department;
		this.year_joining = year_joining;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getGender() {
		return gender;
	}
	public String getDepartment() {
		return department;
	}
	public int getYear_joining() {
		return year_joining;
	}
	public double getSalary() {
		return salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + ", department="
				+ department + ", year_joining=" + year_joining + ", salary=" + salary + "]";
	}
	

}
