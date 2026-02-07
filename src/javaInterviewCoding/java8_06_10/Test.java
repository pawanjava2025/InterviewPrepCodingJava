package javaInterviewCoding.java8_06_10;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		String str="Loans and deposits are the two foundational activities of commercial banking, representing the core mechanism by which banks operate and generate profit. Deposits are funds placed into a bank by individuals and businesses for safekeeping, forming the bank's primary source of liabilities, or funds owed to its customers. These can take various forms, such as demand deposits in checking accounts that can be withdrawn at any time, or time deposits like fixed deposits and certificates of deposit, which are held for a specific period for a higher interest rate. A bank then uses the bulk of these deposits to extend loans, a process known as financial intermediation. This means lending money to borrowers—such as for a home, business expansion, or education—and charging them interest at a higher rate than what is paid to depositors. The difference between the interest earned on loans and the interest paid on deposits is the bank's net interest margin, which constitutes its main source of income. This symbiotic relationship is crucial to the economy, as it channels excess funds from savers to borrowers who need capital for investment and spending, a cycle often described as \"deposits create loans, and loans create deposits\". While the traditional view sees deposits as the source of funds for loans, modern banking theory acknowledges that when a bank issues a loan, it essentially creates a new deposit in the borrower's account, expanding the money supply. This process is regulated by central banks through mechanisms like reserve requirements, ensuring stability in the banking system.";
			countRepetetativeWords(str);
			highLightSecondRecurring(str);
			countVowelWords(str);
		
	}

	private static void countVowelWords(String str) {
		long count = Arrays.stream(str.split("\\w+"))
				.filter(w -> w.matches(".*[aeiouAEIOU].*"))
				.peek(System.out::println)
				.count();
		
		System.out.println("total words with vowel"+count);
				
		
	}

	private static void highLightSecondRecurring(String str) {
		List<String> words = Arrays.asList(str.toLowerCase()				.split("\\w+"));
		Map<String,Long> frequency= words.stream()
				.collect(Collectors.groupingBy(Function.identity(),	LinkedHashMap::new, Collectors.counting()));
		
		String secondRecurring = frequency.entrySet().stream()
				.filter(e -> e.getValue() > 1)
				.skip(1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(null);
		if(secondRecurring !=null) {
			String replaced = str.replaceAll("(?i)\\b"+ secondRecurring+"\\b",
					"["+secondRecurring.toLowerCase()+"]");
			
			System.out.println(replaced);
		}else {
			System.out.println("no second recurring word");
			
		}
		
	}

	private static void countRepetetativeWords(String str) {
		Arrays.stream(str.toLowerCase().split("\\w+"))
			.collect(Collectors.groupingBy(Function.identity(),	Collectors.counting()))
			.entrySet().stream()
            .filter(e -> e.getValue() > 1)
            .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue() + " times"));

		
	}

}
