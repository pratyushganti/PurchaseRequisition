package javaPractise;

public class binarySearch {
	public static void main(String[] args) {
		int a[] = {1,5,3,2,4,6,9,7,8};
		int search = 3;
		for(int i=0;i<a.length;i++) {
			int minIndex = i;
			for(int j=i+1;j<a.length;j++) {
				if(a[j]<a[minIndex]) {
					minIndex = j;
				}
			}
			int temp = a[i];
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}
		int minIndex = 0;
		int maxIndex = a.length;

		
		int result = binarySearchOperation(a,minIndex,maxIndex,search);
		if(result == -1) {
			 System.out.println("Element is not present in array");
		}else {
		System.out.println("Element is present at index: " + result);
		
	}
	public static int binarySearchOperation(int[] a,int minIndex,int maxIndex,int x) {
			
		while(minIndex<maxIndex) {
			int mid = (minIndex+maxIndex)/2;
			// System.out.println("mid"+mid);
			if(a[mid] == x) {
				return mid;
			}else if(x<a[mid]) {
				maxIndex =mid - 1 ;
			}else{
				minIndex = mid +1;
			}
		}
		return -1;
	}
}
