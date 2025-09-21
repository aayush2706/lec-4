import java.util.Scanner;

public class Gcd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter A No");
		int n1 = sc.nextInt();
		
		System.out.print("Enter 2nd No");
		int n2 = sc.nextInt();
		int Gcd = 1;
	 Math.min(n1,n2);
		for(int i =1; i<=Math.min(n1,n2);i++) {
			if(n1%i==0 && n2%i==0) {
				Gcd = i;
			}
		}
		System.out.println(Gcd);
		sc.close();
	}

}
