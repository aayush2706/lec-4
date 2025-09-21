import java.util.Scanner;

public class Divisor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				Scanner sc = new Scanner(System.in);
				System.out.print("Enter A No");
				int digit = sc.nextInt();
				for(int n =1;n<=digit;n++) {
					if(digit%n==0) {
						System.out.print(" "+n);
					}
					
				}
			    sc.close();
			      

	}

}
