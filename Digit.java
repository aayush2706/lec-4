import java.util.Scanner;
public class Digit {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter A No");
	int digit = sc.nextInt();
	int k=0;
	while(digit!=0) {
		digit = digit/10;
		k++;
		
	}
	System.out.println(k);
    sc.close();

	}

}
