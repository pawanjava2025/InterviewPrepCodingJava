package javaInterviewCoding.java8_01_10_Singlton;

class LazySingltonClass{
	private static LazySingltonClass instance;
	
	private LazySingltonClass() {
		
	}
	public static LazySingltonClass getInstance() {
		if(instance == null) {
			instance = new LazySingltonClass();
		}
		return instance;
	}
	
}

public class LazySinglton {
	
	public static void main(String...s) {
		LazySingltonClass instance1 = LazySingltonClass.getInstance();
		LazySingltonClass instance2 = LazySingltonClass.getInstance();
		
		System.out.println(instance1 == instance2);
		
	}

}
