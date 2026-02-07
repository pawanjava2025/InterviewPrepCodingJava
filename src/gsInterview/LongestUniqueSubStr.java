package gsInterview;

import java.util.HashMap;
import java.util.Map;

public class LongestUniqueSubStr {
	
	public static String subString(String input) {
		if(input==null || input.isEmpty()) {
			return "";
		}
		Map<Character,Integer> lastSeen=new HashMap<>();
		int left=0;
		int bestStart=0;
		int bestLen=0;
		for(int right=0; right<input.length(); right++) {
			char currentChar=input.charAt(right);
			if(lastSeen.containsKey(currentChar) && lastSeen.get(currentChar) >= left) {
				left = lastSeen.get(currentChar) + 1;
			}
		}
		return null;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
