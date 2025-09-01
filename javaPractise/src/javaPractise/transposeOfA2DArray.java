package javaPractise;

import java.util.Scanner;

public class transposeOfA2DArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of array:\n ");
		int size = sc.nextInt();
		int[][] a = new int[size][size];
		System.out.println("enter elements into array:\n ");
		for(int i =0 ;i<size;i++) {
			for(int j=0;j<size;j++) {
				a[i][j] = sc.nextInt();
			}
		}
		for(int i =0 ;i<size;i++) {
			for(int j=0;j<size;j++) {
				System.out.print(a[j][i]+" ");
			}
			System.out.println();
		}
	}
}
