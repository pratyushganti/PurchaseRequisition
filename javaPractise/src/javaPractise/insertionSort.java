package javaPractise;

public class insertionSort {
	
		public static void main(String[] args) {
		int a[] = {1,5,3,2,4,6,9,7,8};
		int temp = 0;
		for(int i=1;i<a.length;i++) {
			 temp = a[i];
			int j = i-1;
			while(j>=0 && a[j]>temp) {
				a[j+1] = a[j];
				j--;
			}
			a[j+1] = temp;
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(","+a[i]);
		}
		}
	

}
