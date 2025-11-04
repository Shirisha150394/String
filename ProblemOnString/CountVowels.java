package ProblemOnString;

public class CountVowels {

	public static void main(String[] args) {
		String str="Hello World";
		int Count = 0;
		str=str.toLowerCase();
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                
				Count++;
		}

	}
		System.out.println("Number of vowels in the string: " + Count);
}
}