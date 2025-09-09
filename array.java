//Initializing  and printing 1d array from user end//


package com.codegnan.arrays;

import java.util.Scanner;

public class array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array:");
		int size=sc.nextInt();
		int[] num=new int[size];
		
		for(int i=0;i<size;i++) {
			System.out.println("enter elements into array at index "+i+" is");
			num[i]=sc.nextInt();
		}
		for( int x:num) {
			System.out.print(x+" ");
		}
		System.out.println();
		sc.close();
		
		
		/*
		//printing elements from the array//
		int[] a= {10,30,40};
		/*for(int i=0;i<a.length;i++) {
		System.out.println(a[i]);
		}
		
		
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		for(int b:a) {
			System.out.println(b);
		}*/
		
		
		
	}

}
