import java.util.Scanner;
public class prime {

	public static void main(String[] args) {
       try (Scanner sc = new Scanner(System.in)) {
		System.out.print("Enter A No");
			int digit = sc.nextInt();
			int n;
			for(n =2;n<digit-1;n++) {
				if(digit%n==0) {
					n=digit-1;
				}}
		   sc.close();
	}
	}

}
