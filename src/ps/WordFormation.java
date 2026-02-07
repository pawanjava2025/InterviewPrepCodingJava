package ps;

public class WordFormation {
	public static boolean canFormWord(String[] arr, String target) {
		StringBuilder sb = new StringBuilder();
		for(String s:arr)
			sb.append(s);
		return sb.toString().contains(target);
	}
	public static void main(String...s) {
		String[] arr= {"app", "le","bat"};
		System.out.println(canFormWord(arr, "apple"));
		System.out.println(canFormWord(arr, "batman"));
	}

}
