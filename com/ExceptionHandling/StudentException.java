package com.ExceptionHandling;

import java.util.Scanner;

public class StudentException {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			int totalmarks = 0;
			int count = 0;
			System.out.println(totalmarks / count);
		} catch (ArithmeticException e) {
			System.out.println("Arthmetic Exception");
		}

		try {
			int[] arr = { 1, 2, 3, 4, 5 };
			System.out.println(arr[6]);
		} catch (ArrayIndexOutOfBoundsException e1) {
			System.out.println("Invalid Array index");
		}

		try {
			String username = "sai";
			System.out.println(username.charAt(5));
		} catch (StringIndexOutOfBoundsException e3) {
			System.out.println("Character Exception");
		}

		try {
			String name = null;
			System.out.println(name.length());
		} catch (NullPointerException e2) {
			System.out.println("Null Pointer Exceptioin");
		}

		try {
			System.out.println("Enter Your Marks :");
			int marks = sc.nextInt();
			System.out.println("Student Marks =" + marks);
		} catch (java.util.InputMismatchException e) {
			System.out.println("Input Miss Match");
		}

	}

}
