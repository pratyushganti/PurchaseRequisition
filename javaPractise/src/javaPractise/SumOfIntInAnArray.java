package javaPractise;

public class SumOfIntInAnArray {

	public static void main(String[] args) {
		int[] a = {1,2,3,4,5,6};int sum =0;int length = a.length;
  for(int i=0;i<a.length;i++) {
	  sum = sum+a[i];
  }
 float avg = (float)sum/length;
  System.out.print("sum of the given array elements is : "+sum+"\n");
  System.out.print("average of the given array elements is : "+avg);
	}

}
