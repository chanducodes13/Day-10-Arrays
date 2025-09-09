package com.codegnan.arrays;

import java.util.Scanner;

public class AddAvginArrays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your size");
		int size = sc.nextInt();
		int[] a = new int[size];
		int sum = 0;

		for (int i = 0; i < size; i++) {
			System.out.println("enter elements");
			a[i] = sc.nextInt();
		}
		for (int i = 0; i < size; i++) {
			sum += a[i];
		}
		double avg = (double) sum / size;
		System.out.println(sum);
		System.out.println(avg);
		sc.close();

	}

}
