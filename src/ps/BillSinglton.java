package ps;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javaInterviewCoding.java8_06_10.Employee;

public class BillSinglton {
	
	private BillSinglton() {}
	
	private static class Holder{
		private static final BillSinglton instance= new BillSinglton(); 
	}

	public static BillSinglton getInstance(){
		return Holder.instance;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}
	
	

}
