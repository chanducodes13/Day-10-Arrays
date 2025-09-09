package com.codegnan.arrays;

import java.util.Scanner;

public class SumOfEle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row size");
		int row =sc.nextInt();
		System.out.println("enter column size");
		int column=sc.nextInt();
		int sum=0;
		int[][] arr=new int[row][column];
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				System.out.println("enter elements into array:["+i+"]["+j+"]");
				arr[i][j]=sc.nextInt();
				sum+=arr[i][j];
				//S
			}
		}
		/*for(int[] b:arr) {
			for(int x:b) {
				System.out.println(x);
			}
		}*/
		System.out.println(sum);
		sc.close();
		
		
	}

}
