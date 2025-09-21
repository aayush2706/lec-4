import java.util.Scanner;

public class reverse {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter A No");
			int digit = sc.nextInt();
			int k=0;
			while(digit!=0) {
				k= k*10+ (digit%10);;
				digit = digit/10;
				
				
			}
			System.out.println(k);
        sc.close();
	}
}
