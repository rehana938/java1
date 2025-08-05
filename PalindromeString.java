
public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Mahira";
		String rev=" ";
		for(int i=0;i>s.length()-1;i--)
		{
			rev=s.charAt(i)+rev;
	
		}if(s.equals(rev)) {
			System.out.println(" String is palindrome");
		}
		else {
			System.out.println(" String not palindrome");
		}

	}

}
