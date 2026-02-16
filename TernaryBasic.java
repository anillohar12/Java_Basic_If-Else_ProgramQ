package com.in.dsa;

import java.util.Scanner;

public class TernaryBasic {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number ");
		int n = sc.nextInt();
		
		System.out.println(n+"is"+((n%2==0)?"even":"odd"));
	}

}
