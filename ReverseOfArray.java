package com.codegnan.arrays;

import java.util.Scanner;

public class ReverseOfArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter your size:");
		int size =sc.nextInt();
		int[] a=new int[size];
		for(int i=0;i<size;i++) {
			System.out.print("enter elements into array:");
		     a[i]=sc.nextInt();	
		}
		for(int b:a) {
			System.out.println(b+"  ");
		}
		System.out.println("after reversing the elements");
		
		for(int j=size-1;j>=0;j--) {
			
			System.out.println(a[j]);
			
			
		}
		sc.close();
	
		
		
		

	}

}
