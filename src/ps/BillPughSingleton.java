package ps;

public class BillPughSingleton {
	
	private BillPughSingleton() {
		
	}
	
	private static class Helper{
		private static final BillPughSingleton instance = new BillPughSingleton();
	}
	
	public BillPughSingleton getInstance() {
		return Helper.instance;
	}
	
	public static void main(String[] args) {
			//BillPughSingleton b1=BillPughSingleton.
			//BillPughSingleton b2=new BillPughSingleton();
			//System.out.println(b1==b2);
			

	}

}
