package com.in.dsa;

import java.util.Scanner;

public class SidesOfTriangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER 1st NUMBER");
		int a= sc.nextInt();
		System.out.print("ENTER 2nd NUMBER");
		int b= sc.nextInt();
		System.out.print("ENTER 3rd NUMBER");
		int c= sc.nextInt();
		if(a+b>c || a+c>b || b+c>a) {
			System.out.println("valid");
		}
		else {
			System.out.println("Not Valid");
		}

	}

}
