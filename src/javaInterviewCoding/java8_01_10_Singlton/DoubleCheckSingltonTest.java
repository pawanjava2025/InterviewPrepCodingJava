package javaInterviewCoding.java8_01_10_Singlton;

class DoubleCheckSingltonClass{
	private static volatile DoubleCheckSingltonClass instance;
	private DoubleCheckSingltonClass() {
		
	}
	public static DoubleCheckSingltonClass getInstance() {
		if(instance == null) {
			synchronized (DoubleCheckSingltonClass.class) {
				if(instance == null) {
					instance = new DoubleCheckSingltonClass();
				}
				
			}
		}
		return instance;
	}
}

public class DoubleCheckSingltonTest {

	public static void main(String[] args) {
		DoubleCheckSingltonClass instance1 = DoubleCheckSingltonClass.getInstance();
		DoubleCheckSingltonClass instance2 = DoubleCheckSingltonClass.getInstance();
		
		System.out.println(instance1 == instance2);

	}

}
