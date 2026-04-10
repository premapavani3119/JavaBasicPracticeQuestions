package JavaQuestions;

import java.util.Scanner;

public class FactorialOfNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		int fact = 1;
		System.out.println("factorial of numbe is:");
		for (int i = 0; i <=n; i++) {
			fact = fact * i;

		}
		System.out.println(fact);
	}
}
