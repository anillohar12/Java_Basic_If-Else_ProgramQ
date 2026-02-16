package com.in.dsa;

import java.util.Scanner;

public class Magnitute {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter  Number");
		int n= sc.nextInt();
		
		int magnitute = Math.abs(n);
		if(magnitute<69) {
			System.out.println("The magnitude is smaller than 69");
		}
		else {
			System.out.println("The magnitude is not smaller than 69");
		}
	}

}
