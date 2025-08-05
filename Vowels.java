
public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="javaclass";
		char[] c=s.toCharArray();
		int vowels=1;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') {
			vowels=vowels+1;
			}
			System.out.println("the vowels:"+vowels);
		}

	}

}
