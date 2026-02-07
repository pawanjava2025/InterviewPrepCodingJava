package ps;

import java.util.ArrayList;
import java.util.List;

public final class Immutable {
	private int id;
	private String name;
	private List<Department> department;
	
	public Immutable(int id,String name, List<Department> departments) {
		this.id=id;
		this.name=name;
		this.department=List.copyOf(departments);
	}
	
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public List<Department> getDepartment() {
		return new ArrayList<>(department);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	final class Department{
		private final String deptname;
		public Department(String deptname) {
			this.deptname=deptname;
		}
		public String getDepartName() {
			return deptname;
		}
		
	}

}
