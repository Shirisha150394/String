package ProblemOnString;

public class CountCharecter {

	public static void main(String[] args) {
		String str ="surprise";
		char c ='r';
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==c)
			count++;
		
			}
		
System.out.println("Charecter '" + c + "' appears " +count + "times");
	}

}
