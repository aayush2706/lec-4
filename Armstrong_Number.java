import java.util.Scanner;

public class Armstrong_Number {
  
	public static int digit(int digit) {
		int p =0;
		while(digit!=0) {
				digit= digit/10;
				p++;
			}
		
		return p;
	}
	
	public static int armstrong (int digit,int power) {
		int k =0;
		while(digit!=0) {
		    k = (int) (k + Math.pow(digit%10, power));
		    digit = digit/10;}
		return k;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter A No");
		int digit = sc.nextInt();
	       int power =digit(digit);
	      
	       int newno = armstrong(digit,power);
	       if(newno == digit) {
	    	   System.out.print("True");
	       }else {
	    	   System.out.print("False");
	       }
		
    sc.close();
	}

}
