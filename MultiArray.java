package com.codegnan.arrays;

import java.util.Scanner;

public class MultiArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(System.in);
		System.out.println("enter number of rows");
		int rows=sc.nextInt();
		System.out.println("enter number of column");
		int column=sc.nextInt();
		
		int[][] num=new int[rows][column];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<column;j++) {
				System.out.print("enter elements into array:["+i+"]["+j+"]");
				num[i][j]=sc.nextInt();
			}
		}
		for(int[] a:num) {
			for(int x:a) {
				System.out.print(x+"  ");
			}
			System.out.println();
		}
		sc.close();

	}

}
