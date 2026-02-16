package com.in.dsa;

import java.util.Scanner;

public class FourDigitsNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number");
		int n = sc.nextInt();
		if(n>999 && n<9999) {
			System.out.println("Four Digits Number");
		}
		else {
			System.out.println("Not Four Digits Number");
		}
	}

}
