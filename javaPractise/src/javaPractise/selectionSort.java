package javaPractise;

import java.util.ArrayList;
import java.util.List;

public class selectionSort {
	public static void main(String args[]) {
	int[] a = {2,1,9,6,3,4,2,6,9};
	for(int i=0;i<a.length;i++) {
		int minIndex = i;
		for(int j=i+1;j<a.length;j++) {
			if(a[j] < a[minIndex]) {
				minIndex = j;
			}
		}
		int temp = a[i];
		a[i] = a[minIndex];
		a[minIndex] = temp;
	}
	printDuplicates(a);
	System.out.println();
	System.out.println(printWithoutDuplicates(a));
}
	public static List<Integer> printWithoutDuplicates(int[] a) {
		List<Integer> uniqueArray = new ArrayList<>(a.length);
		for(int value : a) {
			if(!uniqueArray.contains(value)) {
				uniqueArray.add(value);
			}
		}
		return uniqueArray;
}
	public static void printDuplicates(int[] a) {
		boolean[] flag = new boolean[256];
		System.out.print("the duplicate values are --> ");
		for(int i=0;i<a.length;i++) {
			if(flag[a[i]] == true){
				continue;
			}
			int count = 0;
			for(int j=0;j<a.length;j++) {
				int value = a[j];
				if(a[i] == a[j] && i!=j && flag[value] == false) {
					count++;
					flag[value] = true;
					break;
				}
				
				}
			if(count == 1) {
				System.out.print(","+a[i]);
			}
		}
	}
}