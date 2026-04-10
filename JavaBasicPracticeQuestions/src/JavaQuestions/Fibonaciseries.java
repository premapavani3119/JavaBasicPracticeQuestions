package JavaQuestions;

import java.util.Scanner;

public class Fibonaciseries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.if iterations: ");
		int n = sc.nextInt();
		int  n1 =0,n2 =1;
		System.out.println("fibonacci series: ");
		for(int i =0; i<n; i++) {
			System.out.println(n1 + " ");
			int n3 = n1 + n2;
			n1 = n2;
			n2 = n3;
		}
		
		
	}

}
