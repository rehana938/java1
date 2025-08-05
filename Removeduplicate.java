import java.util.Scanner;
public class Removeduplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String result = "";

        for (char c : str.toCharArray()) {
            if (result.indexOf(c) == -1) { // not already in result
                result += c;
            }
        }

        System.out.println(result);


	}

}
