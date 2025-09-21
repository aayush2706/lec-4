import java.util.Scanner;
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter A No");
		int digit = sc.nextInt();
		int k=0;
		int copy = digit;
		while(digit!=0) {
			k= k*10+ (digit%10);;
			digit = digit/10;
		}
		if(copy == k) {
			System.out.println("Number is Palindrome");
			
		}
		else {
			System.out.println("Number is Not a Palindrome");			
		}
        sc.close();

	}

}
