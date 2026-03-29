package practice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Number:");
		int num = sc.nextInt();
		int result = reverse(num);
		System.out.println("The reverse of the number "+ num+" is: "+result);
		sc.close();
	}

	private static int reverse(int num) {
		int rev = 0;
		int n = num;
		while(n > 0) {
			int rem = n % 10;
			rev = rev * 10 + rem;
			n = n/10;
		}
		
		return rev;
	}
	
}
