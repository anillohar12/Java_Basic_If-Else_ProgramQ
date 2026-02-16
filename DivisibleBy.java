package com.in.dsa;

import java.util.Scanner;

public class DivisibleBy {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Nuber");
		int n = sc.nextInt();
		
		if(n%5==0 && n%3==0) {
			System.out.println("ANIL Lohar");
		}
		else if(n%3==0) {
			System.out.println("LOHAR");
		}
		else if(n%5==0 ) {
			System.out.println("ANIL ");
		}
		else {
			System.out.println("LOHAR ANIL");
		}

	}

}
