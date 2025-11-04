package ProblemOnString;

public class ProblemOnPalindrome {

	public static void main(String[] args) {
		String str="Hello";
		String rev =" ";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev +=str.charAt(i);
			if(str.equals(rev))
			System.out.print("Palindrome: true");
			else
				System.out.print("Palindrome: false");	

	}

}
}