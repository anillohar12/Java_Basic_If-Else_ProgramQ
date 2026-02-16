package com.in.dsa;

import java.util.Scanner;

public class GratestOfThree {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st Number ");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Number ");
		int b = sc.nextInt();
		System.out.println("Enter 3rd Number ");
		int c = sc.nextInt();
		
		if(a>b && b>c ) {
			System.out.println("a:"+a);
		}
		else if(b>a && b>c ) {
			System.out.println("b :"+b);
		}
		else {
			System.out.println("c:"+ c);
		}
	}

}
