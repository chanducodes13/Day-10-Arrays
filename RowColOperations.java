package com.codegnan.arrays;

import java.util.Scanner;

public class RowColOperations {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row size");
		int row =sc.nextInt();
		System.out.println("enter column size");
		int column=sc.nextInt();
		int[][] arr=new int[row][column];
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				System.out.println("enter elements into array:["+i+"]["+j+"]");
				arr[i][j]=sc.nextInt();
			}
		}
		 for (int i = 0; i < row; i++) {
	            int rowSum = 0, rowProduct = 1;
	            for (int j = 0; j < column; j++) {
	                rowSum += arr[i][j];
	                rowProduct *= arr[i][j];
	            }
	            System.out.println("Row " + (i+1) + " -> Sum = " + rowSum + ", Product = " + rowProduct);
	        }
		 for (int j = 0; j < column; j++) {
	            int colSum = 0, colProduct = 1;
	            for (int i = 0; i < row; i++) {
	                colSum += arr[i][j];
	                colProduct *= arr[i][j];
	            }
	            System.out.println("Column " + (j+1) + " -> Sum = " + colSum + ", Product = " + colProduct);
	        }
		sc.close();
		}

}
