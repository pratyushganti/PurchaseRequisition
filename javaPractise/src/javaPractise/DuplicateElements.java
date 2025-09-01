package javaPractise;
	import java.util.*;
	
	public class DuplicateElements {
	    public static void main(String[] args) {
	        int count=0;
	        Scanner sc = new Scanner(System.in);
	          System.out.println("enter size of an array");
	          int s = sc.nextInt();
	          int[] a = new int[s];
	          System.out.println("enter Values Into array");
	          for(int i =0;i<s;i++){
	              a[i] = sc.nextInt();
	          }
	          List<Integer> Arr = new ArrayList<>();
	        boolean[] flag = new boolean[256];
	        for(int i=0;i<a.length;i++){
	            if(flag[a[i]] == true){
	                continue;
	             
	            }
	                count = 1;
	            for(int j=i+1;j<a.length;j++){
	                if(a[i] == a[j]){
	                    count++;
	                    flag[a[i]] = true;
	                }
	            }
	            if(count == 2){
	                Arr.add(a[i]);
	            }
	        }
	        System.out.println("Print Duplicate Values"+Arr);
	      
	    }
	}
